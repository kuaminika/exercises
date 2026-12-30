# Zigzag Conversion – Implementation Instructions

## Objective
Implement LeetCode 6: Zigzag Conversion in Java using a 2D character array.

## Instructions

1. Create a 2D character array to represent the zigzag layout.
2. Start filling characters from the top-left corner.
3. Move vertically downward, filling one character per row.
4. Once the bottom row is reached, change direction.
5. Move diagonally upward and one column to the right for each character.
6. Once the top row is reached, change direction again.
7. Repeat the downward and diagonal movements until all input characters have been placed.
8. Traverse the 2D array horizontally, row by row, to reconstruct the converted string.
9. Skip empty positions in the array.
10. Use `StringBuilder` to construct the final result.

## Edge Cases

- `numRows = 1`
- `numRows` greater than or equal to the input length.
- Input length not evenly divisible by the number of rows.
- Empty input string.

## Test Cases

**Example 1**
- Input: `"PAYPALISHIRING"`
- Rows: `3`
- Expected: `"PAHNAPLSIIGYIR"`

**Example 2**
- Input: `"PAYPALISHIRING"`
- Rows: `4`
- Expected: `"PINALSIGYAHRPI"`

**Example 3**
- Input: `"A"`
- Rows: `1`
- Expected: `"A"`

## Constraints

- Keep the 2D array implementation.
- Use separate methods for downward and diagonal movement.
- Do not switch to an alternative algorithm.
- Focus on correctness before optimization.