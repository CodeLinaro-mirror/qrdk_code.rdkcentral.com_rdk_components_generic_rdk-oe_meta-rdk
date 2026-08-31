SUMMARY = "RDK commonutilities"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=24691c8ce48996ecd1102d29eab1216e"

SRC_URI = "git://github.com/rdkcentral/common_utilities.git;protocol=git"

# Release version - 1.5.7
# 08 Sep 2026
SRCREV = "a46323c0452faad036968f4f8c949741cb17d20f"
PV = "1.5.7"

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

