LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI = "git://github.com/rdkcentral/remote_debugger.git;protocol=git;nobranch=1"

# Release version - 1.3.7
# 29 Sep 2026
SRCREV = "884d4329164d37dbfbb84808836b4d3482720d2f"
PV = "1.3.7"
S = "${UNPACKDIR}/${PN}-${PV}"
inherit autotools pkgconfig coverity systemd syslog-ng-config-gen breakpad-logmapper
DEPENDS = "cjson rdk-logger trower-base64 msgpack-c webconfig-framework rbus libsyswrapper"
RDEPENDS:${PN}:append = " bash"
RDEPENDS:${PN}:remove_morty = "bash"
DEPENDS:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'Disable_OTEL', '', 'opentelemetry-cpp', d)}"
RDEPENDS:${PN}:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'Disable_OTEL', '', 'rdk-otel-collector', d)}"
INCLUDE_DIRS = " \
    -I${STAGING_INCDIR} \
    -I${STAGING_INCDIR}/trower-base64 \
    -I${STAGING_INCDIR}/rbus \
    "

EXTRA_OECONF:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'Disable_OTEL', '', '--enable-rdk-otlp', d)}"

SYSLOG-NG_FILTER = "remote-debugger"
SYSLOG-NG_SERVICE_remote-debugger = "remote-debugger.service"
SYSLOG-NG_DESTINATION_remote-debugger = "remote-debugger.log"
SYSLOG-NG_LOGRATE_remote-debugger = "high"
# Breakpad processname and logfile mapping
BREAKPAD_LOGMAPPER_PROCLIST = "remotedebugger"
BREAKPAD_LOGMAPPER_LOGLIST = "remote-debugger.log"
do_install:append () {
        install -d ${D}${bindir}/
        install -d ${D}${sysconfdir}/
        install -d ${D}${base_libdir}/rdk
        install -d ${D}${sysconfdir}/rrd/
        install -d ${D}${systemd_unitdir}/system
        install -m 0644 ${S}/scripts/remote-debugger.service ${D}${systemd_unitdir}/system
        install -m 0755 ${S}/scripts/uploadRRDLogs.sh ${D}${base_libdir}/rdk/
        install -m 0600 ${S}/remote_debugger.json ${D}${sysconfdir}/rrd/
}
SYSTEMD_SERVICE:${PN} += "remote-debugger.service"
FILES:${PN} += " \
                ${sysconfdir}/rrd/remote_debugger.json \
                ${bindir}/remotedebugger \
                ${systemd_unitdir}/system/remote-debugger.service \
                ${base_libdir}/rdk/uploadRRDLogs.sh \
"
