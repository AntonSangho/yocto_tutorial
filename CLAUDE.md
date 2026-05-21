# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 프로젝트 개요

Yocto Project 학습 튜토리얼 저장소. [공식 Quick Start 가이드](https://docs.yoctoproject.org/brief-yoctoprojectqs/index.html)를 기반으로 진행 중.

현재 진행 상태:
- 빌드 의존성 패키지 설치 완료
- BitBake 클론 완료 (`./bitbake/`)
- Poky 레퍼런스 배포판 미클론 (다음 단계)

## 다음 진행 단계

```bash
# 1. Poky 클론 (Yocto 레퍼런스 배포판 + 메타레이어 포함)
git clone https://git.yoctoproject.org/poky
cd poky
git checkout -b my-scarthgap origin/scarthgap  # 최신 LTS 브랜치

# 2. 빌드 환경 초기화 (poky 디렉토리 내에서)
source oe-init-build-env

# 3. 이미지 빌드 (이 시점부터 대용량 디스크 사용)
bitbake core-image-sato

# 4. QEMU 에뮬레이터로 실행
runqemu qemux86-64
```

## BitBake 테스트 실행

```bash
# 단독 실행 (Poky 환경 없이)
export PATH=$(pwd)/bitbake/bin:$PATH
bitbake/bin/bitbake-selftest

# 특정 테스트만 실행
bitbake/bin/bitbake-selftest bb.tests.fetch.FetcherTest.testXxx
```

## 디스크 용량 경고

**`bitbake core-image-sato` 실행 시점부터 대용량 사용.**

| 단계 | 누적 용량 |
|------|-----------|
| 패키지 설치 + BitBake 클론 | ~수백 MB |
| Poky 클론 | ~1–2 GB |
| `bitbake core-image-sato` 빌드 | **50–100 GB+** |
| sstate-cache 누적 (반복 빌드) | 140 GB+ |

공식 권장: **최소 140 GB 여유 공간**, RAM 32 GB 이상.

빌드 디렉토리는 `poky/build/` 하위에 생성되며, `tmp/`, `sstate-cache/`, `downloads/` 가 대부분의 용량을 차지함.

## 저장소 구조

```
yocto_tutorial/
├── bitbake/          # BitBake 빌드 엔진 (git clone)
│   ├── bin/          # bitbake, bitbake-selftest 등 실행파일
│   ├── lib/bb/       # BitBake 핵심 라이브러리
│   └── lib/bb/tests/ # 테스트 스위트
├── README.md         # 진행 기록 (한국어)
└── CLAUDE.md
```

Poky 클론 후 추가될 주요 디렉토리:
- `poky/meta/` — 핵심 레이어 (레시피, 클래스)
- `poky/meta-poky/` — Poky 배포판 설정
- `poky/build/conf/local.conf` — 빌드 타겟/옵션 설정 파일
