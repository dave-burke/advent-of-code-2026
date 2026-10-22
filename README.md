# Advent of Code 2026

These are my solutions to the [Advent of Code 2026](https://adventofcode.com/2026) challenge.

## Usage

```sh
./run.sh [day number] [part number]
```

The `main` function in `App` will execute the code for a given day based on input in `src/main/resources/day[number].txt`

The given `Day` class will process the input and return a result, which `App` will print to `stdout`.

## Testing

Each day has a unit test. It can be used to process the sample input given on the Advent of Code web site. That way the
process can be built using TDD.
