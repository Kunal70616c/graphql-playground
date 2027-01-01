#!/usr/bin/env bash
# Usage: ./smoke-test.sh [url]
URL="${1:-http://localhost:8080/graphql}"
pass=0
fail=0

# check <name> <JSON request body> <text expected in the response>
check() {
  res=$(curl -s -X POST "$URL" -H 'Content-Type: application/json' -d "$2")
  if [[ "$res" == *"$3"* ]]; then
    echo "PASS  $1"
    pass=$((pass + 1))
  else
    echo "FAIL  $1"
    echo "      got: $res"
    fail=$((fail + 1))
  fi
}

check "list books" \
  '{"query":"{ books { title } }"}' '"title":"Persuasion"'

check "nested author" \
  '{"query":"{ book(id: \"1\") { title author { name } } }"}' '"name":"Frank Herbert"'

check "author with books" \
  '{"query":"{ author(id: \"2\") { books { title } } }"}' '"title":"Emma"'

check "aliases and fragments" \
  '{"query":"{ a: book(id: \"1\") { ...f } b: book(id: \"2\") { ...f } } fragment f on Book { title }"}' '"b":{"title":"Emma"}'

check "variables and directives" \
  '{"query":"query Q($id: ID!, $a: Boolean!) { book(id: $id) { title author @include(if: $a) { name } } }","variables":{"id":"3","a":false}}' '{"book":{"title":"Persuasion"}}'

check "missing book is null" \
  '{"query":"{ book(id: \"99\") { title } }"}' '"book":null'

check "unknown field is rejected" \
  '{"query":"{ books { price } }"}' '"errors"'

check "schema introspection" \
  '{"query":"{ __schema { queryType { name } } }"}' '"name":"Query"'

echo
echo "$pass passed, $fail failed"
[[ $fail -eq 0 ]]
