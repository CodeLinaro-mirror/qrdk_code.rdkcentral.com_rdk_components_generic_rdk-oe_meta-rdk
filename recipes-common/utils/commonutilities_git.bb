SUMMARY = "RDK commonutilities"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=24691c8ce48996ecd1102d29eab1216e"

SRC_URI = "git://github.com/rdkcentral/common_utilities.git;protocol=git"

# Release version - 1.6.0
# 08 Sep 2026
SRCREV = "7eb71fcdfa267b3c966abc9039751b4b30ff7fee"
PV = "1.6.0"

DEPENDS +=" cjson curl rdk-logger rdkcertconfig"

#uncomment the follwoing line to turn on debugging
#CFLAGS:append = " -DCURL_DEBUG"

CFLAGS:append = " \
                -DRDK_LOGGER \
                -DUSE_LEGACY_LOGGER_INIT \
                "

S = "${UNPACKDIR}/${PN}-${PV}"

# Enable mTLS cert-selector path for uploadutils
EXTRA_OECONF:append = " --enable-rdkcertselector=yes --enable-mountutils=yes"

inherit autotools pkgconfig coverity

