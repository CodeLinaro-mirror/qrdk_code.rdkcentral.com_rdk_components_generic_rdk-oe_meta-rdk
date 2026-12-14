SUMMARY = "Crash Upload Utility for RDK Platforms"
SECTION = "console/utils"
LICENSE = "Apache-2.0"

LIC_FILES_CHKSUM = "file://../LICENSE;md5=377ffe30094aa2a7a3e56ea7aa355abd"
SRC_URI = "git://github.com/rdkcentral/${BPN}.git;protocol=https;nobranch=1;name=crashupload"

# Release version - 2.3.0
SRCREV_crashupload = "a6fb93e8d0f43085ff0805cf9c7e8b207aca35a1"
PV = "2.3.0"
PR = "r0"

S = "${UNPACKDIR}/${PN}-${PV}/c_sourcecode"
SRCREV_FORMAT = "crashupload"

DEPENDS = "glib-2.0 libsyswrapper"

export LINK = "${LD}"

CFLAGS:append = " \
                -I=${libdir}/glib-2.0/include \
                -I=${includedir}/glib-2.0 \
                -DT2_EVENT_ENABLED \
                -DRDK_LOGGER \
                -DRBUS_API_ENABLED \
                "

export GLIBS = "-lglib-2.0 -lz"
export USE_DBUS = "y"

LDFLAGS += "-Wl,-O1"

inherit systemd coverity autotools pkgconfig

DEPENDS:append = " \
                 openssl \
                 libarchive \
                 commonutilities \
                 rfc \
                 telemetry \
                 "

do_install() {
        install -d ${D}${base_libdir}/rdk
        install -m 0755 ${S}/../uploadDumps.sh ${D}${base_libdir}/rdk
        install -m 0755 ${S}/../runDumpUpload.sh ${D}${base_libdir}/rdk
        install -d ${D}${bindir}
        install -m 0755 ${B}/src/crashupload ${D}${bindir}/crashupload
}

do_install:append:wrynose() {
        sed -i '1s|^#!/bin/busybox|#!/usr/bin/busybox|' ${D}${base_libdir}/rdk/uploadDumps.sh
        sed -i '1s|^#!/bin/busybox|#!/usr/bin/busybox|' ${D}${base_libdir}/rdk/runDumpUpload.sh
}

RDEPENDS:${PN} += "busybox"
RDEPENDS:${PN} += "commonutilities"

PACKAGE_BEFORE_PN += "${PN}-conf"

FILES:${PN} += "${base_libdir}/rdk/uploadDumps.sh"
FILES:${PN}:append = " ${bindir}/crashupload"
FILES:${PN}:append = " ${base_libdir}/rdk/runDumpUpload.sh"
