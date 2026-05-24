# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

SUMMARY = "Create standard barcodes with Python. No external modules needed. (optional Pillow support included)."
HOMEPAGE = "https://github.com/WhyNotHugo/python-barcode"
# NOTE: License in setup.py/PKGINFO is: MIT
# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENCE;md5=35d0d8db1a67111707ed3b7603b197e0"

SRC_URI[sha256sum] = "3b1825fbdb11e597466dff4286b4ea9b1e86a57717b59e563ae679726fc854de"

inherit pypi setuptools3
DEPENDS += "python3-setuptools-scm-native"

# The following configs & dependencies are from setuptools extras_require.
# These dependencies are optional, hence can be controlled via PACKAGECONFIG.
# The upstream names may not correspond exactly to bitbake package names.
# The configs are might not correct, since PACKAGECONFIG does not support expressions as may used in requires.txt - they are just replaced by text.
#
# Uncomment this line to enable all the optional features.
#PACKAGECONFIG ?= "images"
PACKAGECONFIG[images] = ",,,python3-pillow"


# WARNING: the following rdepends are determined through basic analysis of the
# python sources, and might not be 100% accurate.
RDEPENDS:${PN} += "python3-compression python3-core python3-logging python3-stringold python3-xml"

# WARNING: We were unable to map the following python package/module
# dependencies to the bitbake packages which include them:
#    Image
#    ImageDraw
#    ImageFont
#    PIL
#    pytest

PYPI_PACKAGE = "python-barcode"
