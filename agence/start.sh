#!/bin/bash

LOG_DIR=".logs"
mkdir -p $LOG_DIR

function start_agence() {
    local profile="$1"
    local port="$2"
    local pid_file="$LOG_DIR/agence_$port.pid"

    mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=$profile" &
    echo $! > "$pid_file"
}

start_agence "voyages_etoiles" "8080"
start_agence "horizon_bleu" "8081"
start_agence "destinations_privilege" "8082"
