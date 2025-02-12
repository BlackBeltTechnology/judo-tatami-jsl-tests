#!/usr/bin/env bash

set -e

mvn clean

 rm -rf ./application

./judo.sh generate

./judo.sh stop build start
