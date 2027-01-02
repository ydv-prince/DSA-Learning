# [Overlapping Rectangles](https://www.geeksforgeeks.org/problems/overlapping-rectangles1924/1)
## Easy
Given two rectangles, find if the given two rectangles overlap or not. A rectangle is denoted by providing the x and y coordinates of two points: the left top corner and the right bottom corner of the rectangle. Two rectangles sharing a side are considered overlapping. (l1[] and r1[] are the extreme points of the first rectangle and l2[] and r2[] are the extreme points of the second rectangle).Note: It may be assumed that all sides of rectangles are parallel to the coordinate axis (2 sides parallel to X axis and other sides to Y axis).Examples:Input: l1[] = [0, 10], r1[] = [10, 0], l2[] = [5, 5], r2[] = [15, 0]
Output: true
Explanation: The rectangles overlap.Input: l1[] = [0, 2], r1[] = [1, 1], l2[] = [-2, 0], r2[] = [0, -3]
Output: false
Explanation: The rectangles do not overlap.

Constraints:-10^9 ≤ l1[i], r1[i], l2[i], r2[i] ≤ 10^9
l1.size() = 2
r1.size() = 2
l2.size() = 2
r2.size() = 2