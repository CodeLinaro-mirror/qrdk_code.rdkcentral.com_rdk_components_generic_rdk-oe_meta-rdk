SUMMARY = "RDK commonutilities"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=24691c8ce48996ecd1102d29eab1216e"

SRC_URI = "git://github.com/rdkcentral/common_utilities.git;protocol=git"

# Release version - 1.5.6
# 28 Aug 2026
SRCREV = "49b41cda91c31769b2fb376e98729971f670a6ae"
PV = "1.5.6"

DEPENDS +=" cjson curl rdk-logger rdkcertconfig"

#uncomment the follwoing line to turn on debugging
#CFLAGS_append = " -DCURL_DEBUG"

CFLAGS_append = " \
                -DRDK_LOGGER \
                -DUSE_LEGACY_LOGGER_INIT \
                "

S = "${WORKDIR}/git"

# Enable mTLS cert-selector path for uploadutils
EXTRA_OECONF_append = " --enable-rdkcertselector=yes --enable-mountutils=yes"

inherit autotools pkgconfig coverity

