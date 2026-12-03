#!/usr/bin/env bash

set -e

if [[ $# == 0 ]]; then
	echo "Usage: get_puzzle_text.sh [daynum]"
	exit 1
fi
COOKIE_FILE="src/main/resources/cookie.txt"
if [[ ! -r "${COOKIE_FILE}" ]]; then
	echo "No cookie file found at ${COOKIE_FILE}"
	exit 1
fi

YEAR=2026
DAY="${1}"

ZERO_DAY=$(printf %02d ${DAY})
PUZZLE_DIR="src/main/resources/day${ZERO_DAY}"
PUZZLE_FILE="${PUZZLE_DIR}/puzzle.txt"

curl "https://adventofcode.com/${YEAR}/day/${DAY}" --compressed \
	-H "Cookie: $(cat ${COOKIE_FILE})" |
	pandoc -f html -t gfm >"${PUZZLE_FILE}"
