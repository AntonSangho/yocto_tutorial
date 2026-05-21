# Adding a custom layer 

1. navigate one level above the the directory wherer you cloned yocto.
2. set up your bitbake work environment
```
source poky/oe-init-build-env build-rip
```
3. puts you back in the build-rpi diectory 
4. Create  new layer for your application
```
$ bitbake-layers create-layer ../meta-gattd
NOTE: Starting bitbake server...
Add your new layer with 'bitbake layers add -layer../ merta-gattd'
```
5. Name your layer whatwever you like, but please adhere to the merta-prefix convention.
6. cd ../meta-gattd 
7. tree
conf
layer.conf
copyinbg.mit
readme
recipes-example 
8. mv recipes-example recipes-gattd 
9. cd recipes-gattd
mv example gattd 
10. cd gattd 
mv example_0.1.bb gattd_0.1.bb
11. cat gattd_0.1.bb 

# Adding to work image 
1. cd ../../..
2. git clone -b scarthgap https://github.com/fvasques/meta-gattd.git 
3. fvasquez -> meta-gattd 
4. source poky/oe-init-build-env build-rpi
5. set a bunch of environment variables and puts you back in the build-rpi directory 
6. bitbake-layers add-layer ../meta-gattd 
7. replace 'meta-gattd'with the name of your layer 
8. bitbake-layers show-layers 
9. show total of nine layers in the list
10. CORE_IMAGE_EXTRA_INSTALL += "gattd"
11. use IMAGE_INSTALL:append = "gattd" or CORE_IMAGE_EXTRA_INSTALL +="gattd"
12. bitbake rpi-test-image 


