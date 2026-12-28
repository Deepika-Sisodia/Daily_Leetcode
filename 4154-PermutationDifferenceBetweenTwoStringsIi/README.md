# 4154. Permutation Difference Between Two Strings II

**Difficulty:** Medium  
[View on LeetCode](https://leetcode.com/problems/permutation-difference-between-two-strings-ii/)

---

You are given two strings `s` and `t` of the **same** length, consisting of lowercase English letters, where `t` is an **anagram** of `s`.

A pairing is **valid** if every index `i` of `s` is paired with **exactly one** index `j` of `t` such that `s[i] == t[j]`, and every index of `t` is used **exactly once**.

The **permutation difference** of a pairing is the sum of `|i - j|` over all pairs `(i, j)`, where `|i - j|` denotes the **absolute** difference between `i` and `j`.

Return the **minimum** possible **permutation difference** among all valid pairings.

**Example 1:**

**Input:** s = "abc", t = "bac"

**Output:** 2

**Explanation:**

Every character occurs exactly once, so only one pairing is possible:

<table border="1" bordercolor="#ccc" cellpadding="5" cellspacing="0" style="border-collapse:collapse;">
	<thead>
		<tr>
			<th scope="col" style="text-align:center;">Character</th>
			<th scope="col" style="text-align:center;">Indices in s</th>
			<th scope="col" style="text-align:center;">Indices in t</th>
			<th scope="col" style="text-align:center;">Pairs Chosen</th>
			<th scope="col" style="text-align:center;">Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="text-align:center;">&#39;a&#39;</td>
			<td style="text-align:center;">0</td>
			<td style="text-align:center;">1</td>
			<td style="text-align:center;">(0, 1)</td>
			<td style="text-align:center;">|0 - 1| = 1</td>
		</tr>
		<tr>
			<td style="text-align:center;">&#39;b&#39;</td>
			<td style="text-align:center;">1</td>
			<td style="text-align:center;">0</td>
			<td style="text-align:center;">(1, 0)</td>
			<td style="text-align:center;">|1 - 0| = 1</td>
		</tr>
		<tr>
			<td style="text-align:center;">&#39;c&#39;</td>
			<td style="text-align:center;">2</td>
			<td style="text-align:center;">2</td>
			<td style="text-align:center;">(2, 2)</td>
			<td style="text-align:center;">|2 - 2| = 0</td>
		</tr>
	</tbody>
</table>

The permutation difference is `1 + 1 + 0 = 2`.

**Example 2:**

**Input:** s = "aab", t = "aba"

**Output:** 2

**Explanation:**

The character `'a'` occurs twice, so its two occurrences can be paired in two ways. The optimal one is shown below:

<table border="1" bordercolor="#ccc" cellpadding="5" cellspacing="0" style="border-collapse:collapse;">
	<thead>
		<tr>
			<th scope="col" style="text-align:center;">Character</th>
			<th scope="col" style="text-align:center;">Indices in s</th>
			<th scope="col" style="text-align:center;">Indices in t</th>
			<th scope="col" style="text-align:center;">Pairs Chosen</th>
			<th scope="col" style="text-align:center;">Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="text-align:center;">&#39;a&#39;</td>
			<td style="text-align:center;">0, 1</td>
			<td style="text-align:center;">0, 2</td>
			<td style="text-align:center;">(0, 0), (1, 2)</td>
			<td style="text-align:center;">|0 - 0| + |1 - 2| = 1</td>
		</tr>
		<tr>
			<td style="text-align:center;">&#39;b&#39;</td>
			<td style="text-align:center;">2</td>
			<td style="text-align:center;">1</td>
			<td style="text-align:center;">(2, 1)</td>
			<td style="text-align:center;">|2 - 1| = 1</td>
		</tr>
	</tbody>
</table>

The minimum permutation difference is `1 + 1 = 2`.

**Example 3:**

**Input:** s = "abba", t = "baab"

**Output:** 4

**Explanation:**

Both characters occur twice, so each can be paired in two ways. The optimal one is shown below:

<table border="1" bordercolor="#ccc" cellpadding="5" cellspacing="0" style="border-collapse:collapse;">
	<thead>
		<tr>
			<th scope="col" style="text-align:center;">Character</th>
			<th scope="col" style="text-align:center;">Indices in s</th>
			<th scope="col" style="text-align:center;">Indices in t</th>
			<th scope="col" style="text-align:center;">Pairs Chosen</th>
			<th scope="col" style="text-align:center;">Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="text-align:center;">&#39;a&#39;</td>
			<td style="text-align:center;">0, 3</td>
			<td style="text-align:center;">1, 2</td>
			<td style="text-align:center;">(0, 1), (3, 2)</td>
			<td style="text-align:center;">|0 - 1| + |3 - 2| = 2</td>
		</tr>
		<tr>
			<td style="text-align:center;">&#39;b&#39;</td>
			<td style="text-align:center;">1, 2</td>
			<td style="text-align:center;">0, 3</td>
			<td style="text-align:center;">(1, 0), (2, 3)</td>
			<td style="text-align:center;">|1 - 0| + |2 - 3| = 2</td>
		</tr>
	</tbody>
</table>

The minimum permutation difference is `2 + 2 = 4`.

**Constraints:**

- `1 <= s.length == t.length <= 5 * 10^5`
- `s` and `t` consist of lowercase English letters.
- `t` is an anagram of `s`.
