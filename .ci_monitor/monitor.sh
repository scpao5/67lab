#!/data/data/com.termux/files/usr/bin/bash
# CI monitor: poll GitHub Actions every 30s, append timestamped status to log.
LOG=/data/data/com.termux/files/home/sslab/.ci_monitor/ci_watch.log
TOKEN=$(cat /data/data/com.termux/files/home/.config/gh-token)
REPO=scpao5/67lab

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') $1" >> "$LOG"; }

log "=== monitor started (30s) ==="
LAST=""
while true; do
  JSON=$(curl -s -m 25 -H "Authorization: Bearer $TOKEN" \
    "https://api.github.com/repos/$REPO/actions/runs?per_page=1")
  RES=$(echo "$JSON" | python3 -c "
import sys,json
try:
  d=json.load(sys.stdin)
  r=d['workflow_runs'][0]
  print(r['id'], r['status'], r.get('conclusion'), r['head_sha'][:7])
except Exception as e:
  print('PARSE_ERROR', e)
" 2>/dev/null)

  if [ "$RES" != "$LAST" ]; then
    log "CHANGE: $RES"
    LAST="$RES"
  else
    log "same: $RES"
  fi
  sleep 30
done
