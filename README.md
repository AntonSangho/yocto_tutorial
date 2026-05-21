# Yocto project 

리눅스의 배포판을 쉽게 빌드할 수 있도록 만든 오픈소스 프로젝트입니다. 

# Yocto Project 튜토리얼 진행 기록

참고: https://docs.yoctoproject.org/brief-yoctoprojectqs/index.html

---

## ✅ Step 1. 빌드 호스트 패키지 설치

```bash
sudo apt-get install build-essential chrpath cpio debianutils diffstat file gawk gcc git iputils-ping libacl1 locales python3 python3-git python3-jinja2 python3-pexpect python3-pip python3-subunit socat texinfo unzip wget xz-utils zstd
```

```bash
locale --all-locales | grep en_US.utf8
```

## ✅ Step 2. BitBake 클론

```bash
git clone https://git.openembedded.org/bitbake
```

BitBake는 Yocto의 빌드 엔진. 레시피(.bb)를 읽고 태스크를 실행한다.

## ✅ Step 3. 외장하드 설정 (용량 절약)

내장 SSD 부족 문제를 미리 해결. 외장하드(/dev/sda1, 458GB)를 ext4로 포맷하고
빌드 대용량 디렉토리를 외장하드로 지정.

- 마운트 위치: `/mnt/shared`
- fstab 자동 마운트 등록 완료 (UUID 기반)

## ✅ Step 4. Poky 클론

```bash
git clone https://git.yoctoproject.org/poky -b scarthgap
```

Poky = Yocto 레퍼런스 배포판. meta, meta-poky 레이어와 oe-init-build-env 스크립트 포함.

## ✅ Step 5. 빌드 환경 초기화

```bash
cd poky
source oe-init-build-env build
```

build/conf/local.conf, bblayers.conf 생성됨.

## ✅ Step 6. local.conf 빌드 경로 설정

```
DL_DIR     = "/mnt/shared/yocto/downloads"
SSTATE_DIR = "/mnt/shared/yocto/sstate-cache"
TMPDIR     = "/mnt/shared/yocto/tmp"
```

## ⬜ Step 7. 이미지 빌드 (다음 단계)

```bash
bitbake core-image-minimal
```

## ⬜ Step 8. QEMU로 실행

```bash
runqemu qemux86-64
```

---

체크포인트 질문 및 오답노트 → [study_notes.md](./study_notes.md)
