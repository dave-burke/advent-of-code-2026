#!/bin/bash

set -e

usage() {
	echo "Usage: run.sh [day] [part]"
	echo
	echo "[day] is required"
	echo "[part] defaults to 1"
}

if [[ $# == 0 ]]; then
	usage
	exit 1
fi

DAY=$1

if [[ $# > 1 ]]; then
	PART=$2
else
	PART=1
fi

./gradlew run --args="$DAY $PART"
