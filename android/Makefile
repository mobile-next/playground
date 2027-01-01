APK_DIR  = app/build/outputs/apk
VERSION ?= dev
# the first has OkHttp 5 and Ktor, the second OkHttp 4
APK_OUT  = Playground-$(VERSION).apk
APK_OUT4 = Playground-$(VERSION)-okhttp4.apk

# Gradle knows when they are up to date
.PHONY: all clean lint $(APK_OUT) $(APK_OUT4)

all: $(APK_OUT) $(APK_OUT4)

$(APK_OUT):
	./gradlew assembleOkhttp5Debug
	cp $(APK_DIR)/okhttp5/debug/app-okhttp5-debug.apk $@

$(APK_OUT4):
	./gradlew assembleOkhttp4Debug
	cp $(APK_DIR)/okhttp4/debug/app-okhttp4-debug.apk $@

lint:
	./gradlew lintOkhttp5Debug lintOkhttp4Debug

clean:
	./gradlew clean
	rm -f Playground-*.apk
