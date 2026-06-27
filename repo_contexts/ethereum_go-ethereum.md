# Technical System Context: ethereum/go-ethereum

**Repository URL:** https://github.com/ethereum/go-ethereum
**Primary Language:** Go
**Description:** Go implementation of the Ethereum protocol

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .dockerignore
- .gitattributes
- .gitea/
  - workflows/
- .github/
  - CODEOWNERS
  - CONTRIBUTING.md
  - ISSUE_TEMPLATE/
  - no-response.yml
  - stale.yml
  - workflows/
- .gitignore
- .gitmodules
- .golangci.yml
- .mailmap
- AGENTS.md
- AUTHORS
- COPYING
- COPYING.LESSER
- Dockerfile
- Dockerfile.alltools
- Makefile
- README.md
- SECURITY.md
- accounts/
  - abi/
  - accounts.go
  - accounts_test.go
  - errors.go
  - external/
  - hd.go
  - hd_test.go
  - keystore/
  - manager.go
  - scwallet/
  - sort.go
  - url.go
  - url_test.go
  - usbwallet/
- appveyor.yml
- beacon/
  - blsync/
  - engine/
  - light/
  - merkle/
  - params/
  - types/
- build/
  - bot/
  - checksums.txt
  - ci-notes.md
  - ci.go
  - deb/
  - goimports.sh
  - nsis.envvarupdate.nsh
  - nsis.geth.nsi
  - nsis.install.nsh
  - nsis.pathupdate.nsh
  - nsis.simplefc.dll
  - nsis.simplefc.source.zip
  - nsis.uninstall.nsh
  - travis_keepalive.sh
  - update-license.go
- cmd/
  - abidump/
  - abigen/
  - blsync/
  - clef/
  - devp2p/
  - era/
  - ethkey/
  - evm/
  - fetchpayload/
  - geth/
  - keeper/
  - rlpdump/
  - utils/
  - workload/
- common/
  - big.go
  - bitutil/
  - bytes.go
  - bytes_test.go
  - compiler/
  - debug.go
  - eta.go
  - eta_test.go
  - fdlimit/
  - format.go
  - hexutil/
  - lru/
  - math/
  - mclock/
  - path.go
  - prque/
  - range.go
  - range_test.go
  - size.go
  - size_test.go
  - test_utils.go
  - types.go
  - types_test.go
- consensus/
  - beacon/
  - clique/
  - consensus.go
  - errors.go
  - ethash/
  - misc/
- console/
  - bridge.go
  - console.go
  - console_test.go
  - prompt/
  - testdata/
- core/
  - .gitignore
  - bench_test.go
  - bintrie_witness_test.go
  - block_validator.go
  - block_validator_test.go
  - blockchain.go
  - blockchain_insert.go
  - blockchain_reader.go
  - blockchain_repair_test.go
  - blockchain_sethead_test.go
  - blockchain_snapshot_test.go
  - blockchain_stats.go
  - blockchain_test.go
  - chain_makers.go
  - chain_makers_test.go
  - dao_test.go
  - error.go
  - eth_transfer_logs_test.go
  - events.go
  - evm.go
  - filtermaps/
  - forkid/
  - gaspool.go
  - gen_genesis.go
  - genesis.go
  - genesis_alloc.go
  - genesis_test.go
  - headerchain.go
  - headerchain_test.go
  - history/
  - mkalloc.go
  - overlay/
  - rawdb/
  - rlp_test.go
  - sender_cacher.go
  - state/
  - state_prefetcher.go
  - state_processor.go
  - state_processor_test.go
  - state_transition.go
  - stateless.go
  - stateless/
  - tracing/
  - txindexer.go
  - txindexer_test.go
  - txpool/
  - types.go
  - types/
  - vm/
- crypto/
  - blake2b/
  - bn256/
  - crypto.go
  - crypto_test.go
  - ecies/
  - keccak.go
  - keccak/
  - keccak_ziren.go
  - kzg4844/
  - secp256k1/
  - secp256r1/
  - signature_cgo.go
  - signature_nocgo.go
  - signature_test.go
  - signify/
- docs/
  - audits/
  - postmortems/
- eth/
  - api_admin.go
  - api_backend.go
  - api_backend_test.go
  - api_debug.go
  - api_debug_test.go
  - api_miner.go
  - backend.go
  - catalyst/
  - downloader/
  - dropper.go
  - ethconfig/
  - fetcher/
  - filters/
  - gasestimator/
  - gasprice/
  - handler.go
  - handler_eth.go
  - handler_eth_test.go
  - handler_snap.go
  - handler_test.go
  - peer.go
  - peerset.go
  - protocols/
  - state_accessor.go
  - sync.go
  - sync_test.go
  - syncer/
  - tracers/
- ethclient/
  - ethclient.go
  - ethclient_test.go
  - example_test.go
  - gen_simulate_block_result.go
  - gen_simulate_call_result.go
  - gethclient/
  - signer.go
  - simulated/
  - types_test.go
- ethdb/
  - batch.go
  - database.go
  - dbtest/
  - iterator.go
  - leveldb/
  - memorydb/
  - pebble/
  - remotedb/
- ethstats/
  - ethstats.go
  - ethstats_test.go
- event/
  - event.go
  - event_test.go
  - example_feed_test.go
  - example_scope_test.go
  - example_subscription_test.go
  - example_test.go
  - feed.go
  - feed_test.go
  - feedof.go
  - feedof_test.go
  - multisub.go
  - multisub_test.go
  - subscription.go
  - subscription_test.go
- go.mod
- go.sum
- graphql/
  - graphiql.go
  - graphql.go
  - graphql_test.go
  - internal/
  - schema.go
  - service.go
- interfaces.go
- internal/
  - blocktest/
  - build/
  - cmdtest/
  - debug/
  - download/
  - era/
  - ethapi/
  - flags/
  - guide/
  - jsre/
  - reexec/
  - shutdowncheck/
  - syncx/
  - tablewriter/
  - telemetry/
  - testlog/
  - testrand/
  - utesting/
  - version/
  - web3ext/
- log/
  - format.go
  - format_test.go
  - handler.go
  - handler_glog.go
  - logger.go
  - logger_test.go
  - root.go
  - root_test.go
- metrics/
  - FORK.md
  - LICENSE
  - README.md
  - config.go
  - counter.go
  - counter_float64.go
  - counter_float_64_test.go
  - counter_test.go
  - cpu.go
  - cpu_disabled.go
  - cpu_enabled.go
  - cputime_nop.go
  - cputime_unix.go
  - debug.go
  - debug_test.go
  - disk.go
  - disk_linux.go
  - disk_nop.go
  - ewma.go
  - ewma_test.go
  - exp/
  - gauge.go
  - gauge_float64.go
  - gauge_float64_test.go
  - gauge_info.go
  - gauge_info_test.go
  - gauge_test.go
  - healthcheck.go
  - histogram.go
  - histogram_test.go
  - influxdb/
  - init_test.go
  - internal/
  - json.go
  - json_test.go
  - log.go
  - memory.md
  - meter.go
  - meter_test.go
  - metrics.go
  - metrics_test.go
  - opentsdb.go
  - opentsdb_test.go
  - prometheus/
  - registry.go
  - registry_test.go
  - resetting_sample.go
  - resetting_timer.go
  - resetting_timer_test.go
  - runtimehistogram.go
  - runtimehistogram_test.go
  - sample.go
  - sample_test.go
  - syslog.go
  - testdata/
  - timer.go
  - timer_test.go
  - validate.sh
  - writer.go
  - writer_test.go
- miner/
  - miner.go
  - miner_test.go
  - ordering.go
  - ordering_test.go
  - payload_building.go
  - payload_building_test.go
  - pending.go
  - stress/
  - worker.go
- node/
  - api.go
  - api_test.go
  - config.go
  - config_test.go
  - database.go
  - defaults.go
  - doc.go
  - endpoints.go
  - errors.go
  - jwt_auth.go
  - jwt_handler.go
  - lifecycle.go
  - node.go
  - node_auth_test.go
  - node_example_test.go
  - node_test.go
  - rpcstack.go
  - rpcstack_test.go
  - utils_test.go
- oss-fuzz.sh
- p2p/
  - config.go
  - config_toml.go
  - dial.go
  - dial_test.go
  - discover/
  - dnsdisc/
  - enode/
  - enr/
  - message.go
  - message_test.go
  - metrics.go
  - msgrate/
  - nat/
  - netutil/
  - peer.go
  - peer_error.go
  - peer_test.go
  - pipes/
  - protocol.go
  - rlpx/
  - server.go
  - server_nat.go
  - server_nat_test.go
  - server_test.go
  - tracker/
  - transport.go
  - transport_test.go
  - util.go
  - util_test.go
- params/
  - bootnodes.go
  - config.go
  - config_test.go
  - dao.go
  - denomination.go
  - forks/
  - network_params.go
  - protocol_params.go
  - verkle_params.go
- rlp/
  - decode.go
  - decode_tail_test.go
  - decode_test.go
  - doc.go
  - encbuffer.go
  - encbuffer_example_test.go
  - encode.go
  - encode_test.go
  - encoder_example_test.go
  - internal/
  - iterator.go
  - iterator_test.go
  - raw.go
  - raw_test.go
  - rlpgen/
  - typecache.go
- rpc/
  - client.go
  - client_example_test.go
  - client_opt.go
  - client_opt_test.go
  - client_test.go
  - context_headers.go
  - doc.go
  - endpoints.go
  - errors.go
  - handler.go
  - http.go
  - http_test.go
  - inproc.go
  - ipc.go
  - ipc_js.go
  - ipc_unix.go
  - ipc_wasip1.go
  - ipc_windows.go
  - json.go
  - metrics.go
  - server.go
  - server_test.go
  - service.go
  - stdio.go
  - subscription.go
  - subscription_test.go
  - testdata/
  - testservice_test.go
  - tracing_test.go
  - types.go
  - types_test.go
  - websocket.go
  - websocket_test.go
- signer/
  - core/
  - fourbyte/
  - rules/
  - storage/
- tests/
  - block_test.go
  - block_test_util.go
  - difficulty_test.go
  - difficulty_test_util.go
  - evm-benchmarks
  - fuzzers/
  - gen_btheader.go
  - gen_difficultytest.go
  - gen_stauthorization.go
  - gen_stenv.go
  - gen_sttransaction.go
  - init.go
  - init_test.go
  - rlp_test.go
  - rlp_test_util.go
  - solidity/
  - state_test.go
  - state_test_util.go
  - testdata
  - transaction_test.go
  - transaction_test_util.go
- trie/
  - bintrie/
  - bytepool.go
  - committer.go
  - database_test.go
  - encoding.go
  - encoding_test.go
  - errors.go
  - hasher.go
  - inspect.go
  - inspect_test.go
  - iterator.go
  - iterator_test.go
  - levelstats.go
  - levelstats_test.go
  - list_hasher.go
  - node.go
  - node_enc.go
  - node_test.go
  - proof.go
  - proof_test.go
  - secure_trie.go
  - secure_trie_test.go
  - stacktrie.go
  - stacktrie_fuzzer_test.go
  - stacktrie_test.go
  - sync.go
  - sync_test.go
  - tracer.go
  - tracer_test.go
  - transitiontrie/
  - trie.go
  - trie_id.go
  - trie_reader.go
  - trie_test.go
  - trienode/
- triedb/
  - database.go
  - database/
  - generate.go
  - generate_test.go
  - hashdb/
  - history.go
  - internal/
  - pathdb/
  - preimages.go
  - preimages_test.go
  - states.go
- version/
  - version.go
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `go.mod`
```mod
module github.com/ethereum/go-ethereum

go 1.24.0

require (
	github.com/Azure/azure-sdk-for-go/sdk/storage/azblob v1.2.0
	github.com/Microsoft/go-winio v0.6.2
	github.com/VictoriaMetrics/fastcache v1.13.0
	github.com/aws/aws-sdk-go-v2 v1.21.2
	github.com/aws/aws-sdk-go-v2/config v1.18.45
	github.com/aws/aws-sdk-go-v2/credentials v1.13.43
	github.com/aws/aws-sdk-go-v2/service/route53 v1.30.2
	github.com/cespare/cp v0.1.0
	github.com/cloudflare/cloudflare-go v0.114.0
	github.com/cockroachdb/pebble v1.1.5
	github.com/consensys/gnark-crypto v0.18.1
	github.com/crate-crypto/go-eth-kzg v1.5.0
	github.com/davecgh/go-spew v1.1.1
	github.com/dchest/siphash v1.2.3
	github.com/deckarep/golang-set/v2 v2.6.0
	github.com/decred/dcrd/dcrec/secp256k1/v4 v4.0.1
	github.com/donovanhide/eventsource v0.0.0-20210830082556-c59027999da0
	github.com/dop251/goja v0.0.0-20230605162241-28ee0ee714f3
	github.com/ethereum/c-kzg-4844/v2 v2.1.6
	github.com/ethereum/go-bigmodexpfix v0.0.0-20250911101455-f9e208c548ab
	github.com/ethereum/hid v1.0.1-0.20260421154323-c2ab8d9bf68a
	github.com/fatih/color v1.16.0
	github.com/ferranbt/fastssz v0.1.4
	github.com/fsnotify/fsnotify v1.6.0
	github.com/gballet/go-libpcsclite v0.0.0-20190607065134-2772fd86a8ff
	github.com/gofrs/flock v0.12.1
	github.com/golang-jwt/jwt/v4 v4.5.2
	github.com/golang/snappy v1.0.0
	github.com/google/gofuzz v1.2.0
	github.com/google/uuid v1.6.0
	github.com/gorilla/websocket v1.4.2
	github.com/graph-gophers/graphql-go v1.3.0
	github.com/hashicorp/go-bexpr v0.1.10
	github.com/holiman/billy v0.0.0-20250707135307-f2f9b9aae7db
	github.com/holiman/bloomfilter/v2 v2.0.3
	github.com/holiman/uint256 v1.3.2
	github.com/huin/goupnp v1.3.0
	github.com/influxdata/influxdb-client-go/v2 v2.4.0
	github.com/influxdata/influxdb1-client v0.0.0-20220302092344-a9ab5670611c
	github.com/jackpal/go-nat-pmp v1.0.2
	github.com/jedisct1/go-minisign v0.0.0-20230811132847-661be99b8267
	github.com/klauspost/compress v1.17.8
	github.com/kylelemons/godebug v1.1.0
	github.com/mattn/go-colorable v0.1.13
	github.com/mattn/go-isatty v0.0.20
	github.com/naoina/toml v0.1.2-0.20170918210437-9fafd6967416
	github.com/peterh/liner v1.1.1-0.20190123174540-a2c9a5303de7
	github.com/pion/stun/v2 v2.0.0
	github.com/protolambda/bls12-381-util v0.1.0
	github.com/protolambda/zrnt v0.34.1
	github.com/protolambda/ztyp v0.2.2
	github.com/rs/cors v1.7.0
	github.com/shirou/gopsutil v3.21.4-0.20210419000835-c7a38de76ee5+incompatible
	github.com/status-im/keycard-go v0.2.0
	github.com/stretchr/testify v1.11.1
	github.com/supranational/blst v0.3.16
	github.com/syndtr/goleveldb v1.0.1-0.20210819022825-2ae1ddf74ef7
	github.com/urfave/cli/v2 v2.27.5
	go.opentelemetry.io/otel v1.40.0
	go.opentelemetry.io/otel/exporters/otlp/otlptrace v1.40.0
	go.opentelemetry.io/otel/exporters/otlp/otlptrace/otlptracegrpc v1.40.0
	go.opentelemetry.io/otel/exporters/otlp/otlptrace/otlptracehttp v1.40.0
	go.opentelemetry.io/otel/sdk v1.40.0
	go.opentelemetry.io/otel/trace v1.40.0
	go.uber.org/automaxprocs v1.5.2
	go.uber.org/goleak v1.3.0
	golang.org/x/crypto v0.47.0
	golang.org/x/exp v0.0.0-20230626212559-97b1e661b5df
	golang.org/x/sync v0.19.0
	golang.org/x/sys v0.40.0
	golang.org/x/text v0.33.0
	golang.org/x/time v0.9.0
	golang.org/x/tools v0.40.0
	google.golang.org/protobuf v1.36.11
	gopkg.in/natefinch/lumberjack.v2 v2.2.1
	gopkg.in/yaml.v3 v3.0.1
)

require (
	github.com/cenkalti/backoff/v5 v5.0.3 // indirect
	github.com/go-logr/logr v1.4.3 // indirect
	github.com/go-logr/stdr v1.2.2 // indirect
	github.com/grpc-ecosystem/grpc-gateway/v2 v2.27.7 // indirect
	go.opentelemetry.io/auto/sdk v1.2.1 // indirect
	go.opentelemetry.io/otel/metric v1.40.0 // indirect
	go.opentelemetry.io/proto/otlp v1.9.0 // indirect
	google.golang.org/genproto/googleapis/api v0.0.0-20260128011058-8636f8732409 // indirect
	google.golang.org/genproto/googleapis/rpc v0.0.0-20260128011058-8636f8732409 // indirect
	google.golang.org/grpc v1.78.0 // indirect
)

require (
	github.com/Azure/azure-sdk-for-go/sdk/azcore v1.7.0 // indirect
	github.com/Azure/azure-sdk-for-go/sdk/internal v1.3.0 // indirect
	github.com/DataDog/zstd v1.4.5 // indirect
	github.com/ProjectZKM/Ziren/crates/go-runtime/zkvm_runtime v0.0.0-20251001021608-1fe7b43fc4d6
	github.com/StackExchange/wmi v1.2.1 // indirect
	github.com/aws/aws-sdk-go-v2/feature/ec2/imds v1.13.13 // indirect
	github.com/aws/aws-sdk-go-v2/internal/configsources v1.1.43 // indirect
	github.com/aws/aws-sdk-go-v2/internal/endpoints/v2 v2.4.37 // indirect
	github.com/aws/aws-sdk-go-v2/internal/ini v1.3.45 // indirect
	github.com/aws/aws-sdk-go-v2/service/internal/presigned-url v1.9.37 // indirect
	github.com/aws/aws-sdk-go-v2/service/sso v1.15.2 // indirect
	github.com/aws/aws-sdk-go-v2/service/ssooidc v1.17.3 // indirect
	github.com/aws/aws-sdk-go-v2/service/sts v1.23.2 // indirect
	github.com/aws/smithy-go v1.15.0 // indirect
	github.com/beorn7/perks v1.0.1 // indirect
	github.com/bits-and-blooms/bitset v1.20.0 // indirect
	github.com/cespare/xxhash/v2 v2.3.0 // indirect
	github.com/cockroachdb/errors v1.11.3 // indirect
	github.com/cockroachdb/fifo v0.0.0-20240606204812-0bbfbd93a7ce // indirect
	github.com/cockroachdb/logtags v0.0.0-20230118201751-21c54148d20b // indirect
	github.com/cockroachdb/redact v1.1.5 // indirect
	github.com/cockroachdb/tokenbucket v0.0.0-20230807174530-cc333fc44b06 // indirect
	github.com/cpuguy83/go-md2man/v2 v2.0.5 // indirect
	github.com/deepmap/oapi-codegen v1.6.0 // indirect
	github.com/dlclark/regexp2 v1.7.0 // indirect
	github.com/emicklei/dot v1.6.2 // indirect
	github.com/fjl/gencodec v0.1.0 // indirect
	github.com/garslo/gogen v0.0.0-20170306192744-1d203ffc1f61 // indirect
	github.com/getsentry/sentry-go v0.27.0 // indirect
	github.com/go-ole/go-ole v1.3.0 // indirect
	github.com/go-sourcemap/sourcemap v2.1.3+incompatible // indirect
	github.com/goccy/go-json v0.10.4 // indirect
	github.com/gogo/protobuf v1.3.2 // indirect
	github.com/golang/protobuf v1.5.4 // indirect
	github.com/
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
## Go Ethereum

Golang execution layer implementation of the Ethereum protocol.

[![API Reference](
https://pkg.go.dev/badge/github.com/ethereum/go-ethereum
)](https://pkg.go.dev/github.com/ethereum/go-ethereum?tab=doc)
[![Go Report Card](https://goreportcard.com/badge/github.com/ethereum/go-ethereum)](https://goreportcard.com/report/github.com/ethereum/go-ethereum)
[![Travis](https://app.travis-ci.com/ethereum/go-ethereum.svg?branch=master)](https://app.travis-ci.com/github/ethereum/go-ethereum)
[![Discord](https://img.shields.io/badge/discord-join%20chat-blue.svg)](https://discord.gg/nthXNEv)
[![Twitter](https://img.shields.io/twitter/follow/go_ethereum)](https://x.com/go_ethereum)

Automated builds are available for stable releases and the unstable master branch. Binary
archives are published at https://geth.ethereum.org/downloads/.

## Building the source

For prerequisites and detailed build instructions please read the [Installation Instructions](https://geth.ethereum.org/docs/getting-started/installing-geth).

Building `geth` requires both a Go (version 1.23 or later) and a C compiler. You can install
them using your favourite package manager. Once the dependencies are installed, run

```shell
make geth
```

or, to build the full suite of utilities:

```shell
make all
```

## Executables

The go-ethereum project comes with several wrappers/executables found in the `cmd`
directory.

|  Command   | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| :--------: | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`geth`** | Our main Ethereum CLI client. It is the entry point into the Ethereum network (main-, test- or private net), capable of running as a full node (default), archive node (retaining all historical state) or a light node (retrieving data live). It can be used by other processes as a gateway into the Ethereum network via JSON RPC endpoints exposed on top of HTTP, WebSocket and/or IPC transports. `geth --help` and the [CLI page](https://geth.ethereum.org/docs/fundamentals/command-line-options) for command line options. |
|   `clef`   | Stand-alone signing tool, which can be used as a backend signer for `geth`.                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
|  `devp2p`  | Utilities to interact with nodes on the networking layer, without running a full blockchain.                                                                                                                                                                                                                                                                                                                                                                                                                                       |
|  `abigen`  | Source code generator to convert Ethereum contract definitions into easy-to-use, compile-time type-safe Go packages. It operates on plain [Ethereum contract ABIs](https://docs.soliditylang.org/en/develop/abi-spec.html) with expanded functionality if the contract bytecode is also available. However, it also accepts Solidity source files, making development much more streamlined. Please see our [Native DApps](https://geth.ethereum.org/docs/developers/dapp-developer/native-bindings) page for details.                                  |
|   `evm`    | Developer utility version of the EVM (Ethereum Virtual Machine) that is capable of running bytecode snippets within a configurable environment and execution mode. Its purpose is to allow isolated, fine-grained debugging of EVM opcodes (e.g. `evm --code 60ff60ff --debug run`).                                                                                                                                                                                                                                               |
| `rlpdump`  | Developer utility tool to convert binary RLP ([Recursive Length Prefix](https://ethereum.org/en/developers/docs/data-structures-and-encoding/rlp)) dumps (data encoding used by the Ethereum protocol both network as well as consensus wise) to user-friendlier hierarchical representation (e.g. `rlpdump --hex CE0183FFFFFFC4C304050583616263`).                                                                                                                                                                                |

## Running `geth`

Going through all the possible command line flags is out of scope here (please consult our
[CLI Wiki page](https://geth.ethereum.org/docs/fundamentals/command-line-options)),
but we've enumerated a few common parameter combos to get you up to speed quickly
on how you can run your own `geth` instance.

### Hardware Requirements

Minimum:

* CPU with 4+ cores
* 8GB RAM
* 1TB free storage space to sync the Mainnet
* 8 MBit/sec download Internet service

Recommended:

* Fast CPU with 8+ cores
* 16GB+ RAM
* High-performance SSD with at least 1TB of free space
* 25+ MBit/sec download Internet service

### Full node on the main Ethereum network

By far the most common scenario is people wanting to simply interact with the Ethereum
network: create accounts; transfer funds; deploy and interact with contracts. For this
particular use case, the user doesn't care about years-old historical data, so we can
sync quickly to the current state of the network. To do so:

```shell
$ geth console
```

This command will:
 * Start `geth` in snap sync mode (default, can be changed with the `--syncmode` flag),
   causing it to download more data in exchange for avoiding processing the entire history
   of the Ethereum network, which is very CPU intensive.
 * Start the built-in interactive [JavaScript console](https://geth.ethereum.org/docs/interacting-with-geth/javascript-console),
   (via the trailing `console` subcommand) through which you can interact using [`web3` methods](https://github.com/ChainSafe/web3.js/blob/0.20.7/DOCUMENTATION.md) 
   (note: the `web3` version bundled within `geth` is very old, and not up to date with official docs),
   as well as `geth`'s own [management APIs](https://geth.ethereum.org/docs/interacting-with-geth/rpc).
   This tool is optional and if you leave it out you can always attach it to an already running
   `geth` instance with `geth attach`.

### A Full node on the Holesky test network

Transitioning towards developers, if you'd like to play around with creating Ethereum
contracts, you almost certainly would like to do that without any real money involved until
you get the hang of the entire system. In other words, instead of attaching to the main
network, you want to join the **test** network with your node, which is fully equivalent to
the main network, but with play-Ether only.

```shell
$ geth --holesky console
```

The `console` subcommand has the same meaning as above and is equally
useful on the testnet too.

Specifying the `--holesky` flag, however, will reconfigure your `geth` instance a bit:

 * Instead of connecting to the main Ethereum network, the client will connect to the Holesky 
   test network, which uses different P2P bootnodes, different network IDs and genesis
   states.
 * Instead of using the default data directory (`~/.ethereum` on Linux for example), `geth`
   will nest itself one level deeper into a `holesky` subfolder (`~/.ethereum/holesky` on
   Linux). Note, on OSX and Linux this also means that attaching to a running testnet node
   requires the use of a custom endpoint since `geth attach` will try to attach to a
   production node endpoint by default, e.g.,
   `geth attach <datadir>/holesky/geth.ipc`. Windows users are not affected by
   this.

*Note: Although some internal protective measures prevent transactions from
crossing over between the main network and test network, you should always
use separate accounts for play and real money. Unless you manually move
accounts, `geth` will by default correctly separate the two networks and will not make any
accounts available between them.*

### Configuration

As an alternative to passing the numerous flags to the `geth` binary, you can also pass a
configuration file via:

```shell
$ geth --config /path/to/your_config.toml
```

To get an idea of how the file should look like you can use the `dumpconfig` subcommand to
export your existing configuration:

```shell
$ geth --your-favourite-flags dumpconfig
```

#### Docker quick start

One of the quickest ways to get Ethereum up and running on your machine is by using
Docker:

```shell
docker run -d --name ethereum-node -v /Users/alice/ethereum:/root \
           -p 8545:8545 -p 30303:30303 \
           ethereum/client-go
```

This will start `geth` in snap-sync mode with a DB memory allowance of 1GB, as the
above command does.  It will also create a persistent volume in your home directory for
saving your blockchain as well as map the default ports. There is also an `alpine` tag
available for a slim version of the image.

Do not forget `--http.addr 0.0.0.0`, if you want to access RPC from other containers
and/or hosts. By default, `geth` binds to the local interface and RPC endpoints are not
accessible from the outside.

### Programmatically interfacing `geth` nodes

As a developer, sooner rather than later you'll want to start interacting with `geth` and the
Ethereum network via your own programs and not manually through the console. To aid
this, `geth` has built-in support for a JSON-RPC based APIs ([standard APIs](https://ethereum.org/en/developers/docs/apis/json-rpc/)
and [`geth` specific APIs](https://geth.ethereum.org/docs/interacting-with-geth/rpc)).
These can be exposed via HTTP, WebSockets and IPC (UNIX sockets on UNIX based
platforms, and named pipes on Windows).

The IPC interface is enabled by default and exposes all the APIs supported by `geth`,
whereas the HTTP and WS interfaces need to manually be enabled and only expose a
subset of APIs due to security reasons. These can be turned on/off and configured as
you'd expect.

HTTP based JSON-RPC API options:

  * `--http` Enable the HTTP-RPC server
  * `--http.addr` HTTP-RPC server listening interface (default: `localhost`)
  * `--http.port` HTTP-RPC server listening port (default: `8545`)
  * `--http.api` API's offered over the HTTP-RPC interface (default: `eth,net,web3`)
  * `--http.corsdomain` Comma separated list of domains from which to accept cross-origin requests (browser enforced)
  * `--ws` Enable the WS-RPC server
  * `--ws.addr` WS-RPC server listening interface (default: `localhost`)
  * `--ws.port` WS-RPC server listening port (default: `8546`)
  * `--ws.api` API's offered over the WS-RPC interface (default: `eth,net,web3`)
  * `--ws.origins` Origins from which to accept WebSocket requests
  * `--ipcdisable` Disable the IPC-RPC server
  * `--ipcpath` Filename for IPC socket/pipe within the datadir (explicit paths escape it)

You'll need to use your own programming environments' capabilities (libraries, tools, etc) to
connect via HTTP, WS or IPC to a `geth` node configured with the above flags and you'll
need to speak [JSON-RPC](https://www.jsonrpc.org/specification) on all transports. You
can reuse the same connection for multiple requests!

**Note: Please understand the security implications of opening up an HTTP/WS based
transport before doing so! Hackers on the internet are actively trying to subvert
Ethereum nodes with exposed APIs! Further, all browser tabs can access locally
running web servers, so malicious web pages could try to subvert locally available
APIs!**

### Operating a private network

Maintaining your own private network is more involved as a lot of configurations taken for
granted in the official networks need to be manually set up.

Unfortunately since [the Merge](https://ethereum.org/en/roadmap/merge/) it is no longer possible
to easily set up a network of geth nodes without also setting up a corresponding beacon chain.

There are three different solutions depending on your use case:

  * If you are looking for a simple way to test smart contracts from go in your CI, you can use the [Simulated Backend](https://geth.ethereum.org/docs/developers/dapp-developer/native-bindings#blockchain-simulator).
  * If you want a convenient single node environment for testing, you can use our [Dev Mode](https://geth.ethereum.org/docs/developers/dapp-developer/dev-mode).
  * If you are looking for a multiple node test network, you can set one up quite easily with [Kurtosis](https://geth.ethereum.org/docs/fundamentals/kurtosis).

## Contribution

Thank you for considering helping out with the source code! We welcome contributions
from anyone on the internet, and are grateful for even the smallest of fixes!

If you'd like to contribute to go-ethereum, please fork, fix, commit and send a pull request
for the maintainers to review and merge into the main code base. If you wish to submit
more complex changes though, please check up with the core devs first on [our Discord Server](https://discord.gg/invite/nthXNEv)
to ensure those changes are in line with the general philosophy of the project and/or get
some early feedback which can make both your efforts much lighter as well as our review
and merge procedures quick and simple.

Please make sure your contributions adhere to our coding guidelines:

 * Code must adhere to the official Go [formatting](https://golang.org/doc/effective_go.html#formatting)
   guidelines (i.e. uses [gofmt](https://golang.org/cmd/gofmt/)).
 * Code must be documented adhering to the official Go [commentary](https://golang.org/doc/effective_go.html#commentary)
   guidelines.
 * Pull requests need to be based on and opened against the `master` branch.
 * Commit messages should be
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
