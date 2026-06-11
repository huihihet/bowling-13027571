# Plan — Bowling Game TDD

## Cycle 1

### Goal
모든 투구가 0점일 때 총점은 0이다 (거터 게임)

### Test Case
- 입력: `roll(0)` × 20회
- 기대 결과: `score()` → `0`

### 구현 범위
- [x] `BowlingGame` 클래스 생성
- [x] `void roll(int pins)` 메서드 — 투구 기록
- [x] `int score()` 메서드 — 0 반환 (거터 게임만 통과할 최소 구현)
- 추가하지 않을 것: 스페어/스트라이크 보너스, 프레임 로직
