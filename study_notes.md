# Yocto 학습 오답노트

체크포인트 질문에 틀리거나 몰랐던 개념을 기록한다.  
형식: 질문 → 내 답변 → 틀린 부분 → 해설

---

## Q1. BitBake는 무엇을 하는 도구인가?

**내 답변:**

>  bitbake는 테스크 실해엔진이다. 레시피 파일을 읽어서 소스를 다운로드하고 패채히고 컴파일 그리 고패키징같은 테스크들을 의존성의 순서 에따라 병렬로 실행한다. make와 비슷하지만 크로스 컴파일과 레이어 시스템을 지원하는것이 특징이다. yocto 분만 아니라 openembedded에서도 사용된다.  

**틀린 부분 / 몰랐던 점:**

> openembedded에 뭐지? 패치가 뭐지? 

**해설:**

> BitBake는 **태스크 실행 엔진**이다. 레시피(.bb 파일)를 읽어서 "소스 다운로드 → 패치 → 컴파일 → 패키징" 같은 태스크들을 의존성 순서에 따라 병렬로 실행한다. Make와 비슷하지만 크로스 컴파일과 레이어 시스템을 지원하는 것이 특징. Yocto뿐 아니라 OpenEmbedded에서도 사용된다.

---

## Q2. Poky와 Yocto Project의 차이는?

**내 답변:**

> poky는 일종의 패포된 버전으로 알고 있다. yocto project의 일부가 아닐까 생각한다. 

**틀린 부분 / 몰랐던 점:**

> 배포판이라는 것은 맞고 실제로 빌드할 수 있는 구체적인 코 드모음이네. bitbake + openembeddedc-re + meta-poky레이어가 함쳐진것이구나 

**해설:**

> **Yocto Project**는 임베디드 Linux 배포판을 만들기 위한 오픈소스 협업 프로젝트 전체를 가리키는 이름(표준, 도구, 가이드라인의 집합).  
> **Poky**는 그 Yocto Project가 제공하는 **레퍼런스 배포판** — 실제로 빌드할 수 있는 구체적인 코드 모음이다. BitBake + OpenEmbedded-Core(meta) + meta-poky 레이어가 합쳐진 것.  
> 비유: Yocto = 자동차 제조 표준, Poky = 그 표준으로 만든 참고용 샘플 자동차.

---

## Q3. `oe-init-build-env`가 하는 일은?

**내 답변:**

> 빌드할 때 초기화를 하는 역할을 한다. 그리고 build 경로로 이동한다.

**틀린 부분 / 몰랐던 점:**

>  conf/local.conf 와 conf/bblayers.conf를 생성한다는 것을 몰랐네 
path에 bitbake 실행경로를 추가한다는 점 
이것을 언제 진행해야하는지 궁금합니다. 터미널을 새 로열떄마다 해야하는 건지 모르겠네요. 초기화를 하는 것은 결국 경로를 새로 만드는 것인가?  

**해설:**

> `source oe-init-build-env [빌드디렉토리]`를 실행하면:
> 1. `build/` 디렉토리와 `conf/local.conf`, `conf/bblayers.conf`를 생성한다.
> 2. `PATH`에 BitBake 실행 경로를 추가한다.
> 3. 현재 셸을 빌드 디렉토리로 이동시킨다.
>
> `source`로 실행해야 하는 이유: 환경변수 변경이 현재 셸에 적용되어야 하기 때문. `./`로 실행하면 자식 프로세스에만 적용되어 PATH가 남지 않는다.

---

## Q4. 레이어(layer)란 무엇인가?

**내 답변:**

> 음.. 모르겠습니다. 

**틀린 부분 / 몰랐던 점:**

> 레이어는 레시피, 설정, 클래스 파일들의 묶금이다. meta-로 시작하는 디렉토리가 레이어 이다. 
 meta는 openEmbedded 핵심 레이어 
 meta-poky는 poky의 배포판 설정 
 meta-raspberrypi는 라즈베리파이의 BSP 레이어 

**해설:**

> 레이어는 **레시피, 설정, 클래스 파일들의 묶음**이다. `meta-`로 시작하는 디렉토리가 레이어다.  
> - `meta` : OpenEmbedded 핵심 레이어 (기본 패키지 레시피)  
> - `meta-poky` : Poky 배포판 설정  
> - `meta-raspberrypi` : 라즈베리파이 BSP 레이어 (외부 추가)  
>
> 레이어를 분리하면 BSP(보드 설정)와 애플리케이션 레시피를 독립적으로 관리할 수 있다. 어떤 레이어를 쓸지는 `bblayers.conf`에 등록한다.

---

## Q5. 레시피(.bb 파일)가 하는 일은?

**내 답변:**

> 모르겠습니다.

**틀린 부분 / 몰랐던 점:**

> 레시피는 소프트웨어 하나를 빌드하는 방법을 기술하는 파일이다. 
패키지 이름_버전.bb 형태로 작성하며, 아래 정보를 담는다. 
 src_uri : 소스위치
 do_compile : 컴파일 방법
 do_install : 설치 방법
 DEPENDS, RDEPENDS : 의존 패키지 
 BitBake는 레시피를 읽고 각 'do_'함수를 테스크로 실행한다. 


**해설:**

> 레시피는 **소프트웨어 하나를 빌드하는 방법을 기술한 파일**이다.  
> `패키지이름_버전.bb` 형태로 작성하며, 아래 정보를 담는다:
> - 소스 위치 (`SRC_URI`)
> - 컴파일 방법 (`do_compile`)
> - 설치 방법 (`do_install`)
> - 의존 패키지 (`DEPENDS`, `RDEPENDS`)
>
> BitBake는 레시피를 읽고 각 `do_` 함수를 태스크로 실행한다.

---

## Q6. `core-image-minimal`과 `core-image-sato`의 차이는?

**내 답변:**

> core-image-minimal은 경량화된 버전 같습니다. sato의 의미는 뭔지 궁금하네요 

**틀린 부분 / 몰랐던 점:**

> core-image-minimal은 cli만 되네요. sato는 gui를 의미하는 거같군요. 

**해설:**

> 둘 다 Yocto가 제공하는 빌드 가능한 이미지 레시피지만 크기와 목적이 다르다.
>
> | | core-image-minimal | core-image-sato |
> |---|---|---|
> | 크기 | 작음 (수십 MB) | 큼 (수백 MB) |
> | GUI | 없음 (CLI만) | 있음 (Sato UI) |
> | 용도 | 기능 테스트, 최소 부팅 확인 | 데스크탑 환경 데모 |
>
> 처음 빌드 테스트는 `core-image-minimal`이 시간이 훨씬 적게 걸려서 권장된다.

---

## 기타 메모

진행하면서 새로 알게 된 개념이나 헷갈린 용어를 자유롭게 추가한다.

| 용어 | 처음 이해 | 수정된 이해 |
|------|-----------|-------------|
| sato |  뭔지모름 |  UI         |
| layer|  계층     |  레시피,파일,설정들의 묶음         |


## Q7. local.conf에서 설정한 MACHINE, DL_DIR, SSTATE_DIR, TMPDIR 변수의 의미와 이번에 수정한 이유는 ? 

> 빌드할 장소를 설정하는것이었고 yocto의 빌드한 후에 용량이 50G이상되는 대용량이기때문에 시스템이 설치되어있는 공간이 아닌 외장하드로 변경하기위해 수정했습니다. 
## Q8. bitbake core-image-minimal 완료 후 실제 이미지 파일이 생성된 경로는 ? 
> /mnt/shared/yocto/dowloads/ 

## 질문
제가 이번에 한것은 데스크톱에 원격 ssh로 접속해서 진행한업니다.만약 내가 현재의 노트북에서 빌드할 경우 외장하드를 연결해서 하는게 같은걸까요? 이떄 ssd나  hdd어떤걸 해야하나요?


Q1. BSP레이어가 없으면 왜 RPI3 이미지를 만들 수 없는가? 
없습니다. machine = "raspberrypi3-64"정의 자체가 meta-rasberrypi안에 있기 때문이다. yocto는 이 레이어가 없으면 rasberrypi3-64가 어떤 cpu를 쓰는지, 어떤 커널 설정이 필요한지, 어떤 부트로더를 써야 하는 지알수 없다. 

Q2. meta-raspberrypi 는 어떤 종류의 파일을 제공하는가? 
- machine 설정( raspberrypi3-64.conf) - cpu 아키텍처 정의 
- 디바이스트리 (.dtb) - 하드웨어 구조 기술 
- 디바이스트리.오버레이 (.dtbo) - 카메라, UART 등 주변 장치 설정
- GPU 펌웨어. 부트파일(bootfiles) - rpi3 고유 부팅에 필요한 파일 
- Wifi 펌웨어 레시피 ( linux-firmware-rpidistro) - BCM434555 칩 드라이버 

Q3. 내 레이어가 meta-raspberrypi와 충돌 없이 공존하려면 무엇이 필요한가? 
우선순위가 낮으면 영향을 덜 주기 때문에 충돌이 없습니다. 
Q4. LAYERSERIES_COMPAT의 역할은? 
특정 버전에 맞춰서 레이어를 만드는 역할이다. 

Q5.DEPENDS와 RDEPENDS의 차이는?
- DEPENDS는 빌드 시점에 필요한것(컴파일러, 빌드 도구), REDEPENDS는 런타임에 이미지안에 같이 설치도야하는 것 입니다.
