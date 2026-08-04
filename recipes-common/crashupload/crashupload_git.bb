SUMMARY = "Crash Upload Utility for RDK Platforms"
SECTION = "console/utils"
LICENSE = "Apache-2.0"

# Extender stays pinned to the legacy shell-script based crashupload; only broadband gets C migrated flow.
#IS_EXTENDER = "${@'true' if 'extender' in (d.getVar('OVERRIDES', False) or '').split(':') else 'false'}"
IS_EXTENDER = "false"
IS_EXTENDER_extender = "true"

LIC_FILES_CHKSUM = "${@bb.utils.contains('IS_EXTENDER', 'true', 'file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e', 'file://../LICENSE;md5=377ffe30094aa2a7a3e56ea7aa355abd', d)}"
SRC_URI = "git://github.com/rdkcentral/${BPN}.git;protocol=https;nobranch=1;name=crashupload"

# Release version - 2.2.1 (broadband) / 1.0.7 (extender)
SRCREV_crashupload = "${@bb.utils.contains('IS_EXTENDER', 'true', 'c17ff99e14e5685d37df83cac3bba3cdb478e13b', '5d53cc4f3a8495fd58ffadf6b0c4b36a6ee51446', d)}"
PV = "${@bb.utils.contains('IS_EXTENDER', 'true', '1.0.7', '2.2.1', d)}"
PR = "${@bb.utils.contains('IS_EXTENDER', 'true', 'r1', 'r0', d)}"

S = "${@bb.utils.contains('IS_EXTENDER', 'true', '${WORKDIR}/git', '${WORKDIR}/git/c_sourcecode', d)}"
SRCREV_FORMAT = "crashupload"

DEPENDS = "glib-2.0 libsyswrapper"

export LINK = "${LD}"

CFLAGS_append = " \
                -I=${libdir}/glib-2.0/include \
                -I=${includedir}/glib-2.0 \
                ${@bb.utils.contains('IS_EXTENDER', 'true', '', '-DT2_EVENT_ENABLED -DRDK_LOGGER -DRBUS_API_ENABLED', d)} \
                "

export GLIBS = "-lglib-2.0 -lz"
export USE_DBUS = "y"

LDFLAGS += "-Wl,-O1"

inherit systemd coverity ${@bb.utils.contains('IS_EXTENDER', 'true', '', 'autotools pkgconfig', d)}

DEPENDS_append = " \
                 ${@bb.utils.contains('IS_EXTENDER', 'true', '', 'openssl libarchive commonutilities rfc telemetry', d)} \
                 "

do_install() {
        install -d ${D}${base_libdir}/rdk
        install -m 0755 ${WORKDIR}/git/uploadDumps.sh ${D}${base_libdir}/rdk
        if [ "${IS_EXTENDER}" = "false" ]; then
            install -m 0755 ${WORKDIR}/git/runDumpUpload.sh ${D}${base_libdir}/rdk
            install -d ${D}${bindir}
            install -m 0755 ${B}/src/crashupload ${D}${bindir}/crashupload
        fi
}

RDEPENDS_${PN} += "busybox"
RDEPENDS_${PN} += "${@bb.utils.contains('IS_EXTENDER', 'true', '', 'commonutilities', d)}"

PACKAGE_BEFORE_PN += "${PN}-conf"

FILES_${PN} += "${base_libdir}/rdk/uploadDumps.sh"
FILES_${PN}_append = "${@bb.utils.contains('IS_EXTENDER', 'true', '', ' ${bindir}/crashupload ${base_libdir}/rdk/runDumpUpload.sh', d)}"
