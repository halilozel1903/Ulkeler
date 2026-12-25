#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 8
shot countries "Tokyo"
tap "Japan"
sleep 3
shot country "377,975 km²"

adb shell input keyevent BACK
adb shell cmd locale set-app-locales "$PKG" --locales tr
launch
sleep 5
shot countries-tr "Ülkeler"
