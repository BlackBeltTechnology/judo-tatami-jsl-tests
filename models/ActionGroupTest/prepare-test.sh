#!/usr/bin/env bash

set -e

./judo.sh stop

mvn clean

 rm -rf ./application

./judo.sh generate

./judo.sh build start
