# DSA Revision Index

Problems are grouped by topic/pattern. Each file has the problem statement, my solutions, and NOTES & INTUITION.

Suggested revision order: top to bottom.

| # | Topic | Folder | Problems | Key ideas |
|---|---|---|---|---|
| 1 | Maths & Basics | [maths/](maths/) | 18 | GCD, primes, powers, number conversions (Roman, words), simple simulations |
| 2 | Bit Manipulation | [bitmanipulation/](bitmanipulation/) | 9 | XOR tricks (pairs cancel out), counting bits, prefix XOR |
| 3 | Arrays | [arrays/](arrays/) | 21 | Kadane, Moore voting, leaders, missing/duplicate numbers, rotation, in-place index marking |
| 4 | Prefix Sum + HashMap | [prefixsum/](prefixsum/) | 8 | Subarray sum = K / divisible by K: store prefix sums (or remainders) in a map |
| 5 | Two Pointers | [twopointers/](twopointers/) | 17 | Sorted-array pair/triplet sums, in-place removal, reversing, merging |
| 6 | Sliding Window | [slidingwindow/](slidingwindow/) | 28 | Fixed and variable windows, "at most K" tricks, monotonic deque for window max |
| 7 | Hashing | [hashing/](hashing/) | 18 | Frequency maps, anagrams, isomorphic mappings, custom HashMap implementations |
| 8 | Strings | [strings/](strings/) | 12 | Parsing, reversing words, prefixes, compression, string building |
| 9 | Binary Search | [binarysearch/](binarysearch/) | 23 | Classic search, rotated arrays, mountain arrays, binary search on the answer |
| 10 | Linked List | [linkedlist/](linkedlist/) | 25 | Dummy node, slow/fast pointers, reversal, cycle detection, merging |
| 11 | Stack & Monotonic Stack | [stack/](stack/) | 22 | Parentheses, expression evaluation, next greater/smaller, histogram problems |
| 12 | Queue & Deque | [queue/](queue/) | 4 | Queue design, simulation with queues, sliding time windows |
| 13 | Heap / Priority Queue | [heap/](heap/) | 6 | Top K, Kth largest, frequency sorting, greedy with a heap |
| 14 | Greedy | [greedy/](greedy/) | 11 | Local best choice: cookies, jump game, gas station, job sequencing, knapsack |
| 15 | Intervals | [intervals/](intervals/) | 6 | Sort by start or end, then merge, insert, or count overlaps |
| 16 | Binary Trees & BST | [trees/](trees/) | 14 | Traversals (pre/in/post/level), DFS vs BFS, height-based checks, BST basics |
| 17 | Graphs | [graphs/](graphs/) | 2 | BFS template, grid DFS/BFS (islands) |
| 18 | Dynamic Programming | [dynamicprogramming/](dynamicprogramming/) | 1 | Recurrence, then memo, then tabulation, then O(1) space |
| 19 | Java Concepts (not DSA) | [javaconcepts/](javaconcepts/) | 2 | Garbage collection / finalize demo, Vector basics |

## Maths & Basics

_GCD, primes, powers, number conversions (Roman, words), simple simulations_

- [BasicMaths](maths/BasicMaths.java)
- [CalculateAmountPaidInTaxes](maths/CalculateAmountPaidInTaxes.java)
- [CountPrimes](maths/CountPrimes.java)
- [DistributeCandieTtoPeople](maths/DistributeCandieTtoPeople.java)
- [FindTheDivisibilityArrayOfString](maths/FindTheDivisibilityArrayOfString.java)
- [FizzBuzz](maths/FizzBuzz.java)
- [HappyNumber](maths/HappyNumber.java)
- [IntegerToEnglishWords](maths/IntegerToEnglishWords.java)
- [IntegerToRoman](maths/IntegerToRoman.java)
- [PlusOne](maths/PlusOne.java)
- [PowerOfThree](maths/PowerOfThree.java)
- [PowerOfTwo](maths/PowerOfTwo.java)
- [PowXN](maths/PowXN.java)
- [PrintThePattern](maths/PrintThePattern.java)
- [RomanToInt](maths/RomanToInt.java)
- [StrictlyPalindromicNumber](maths/StrictlyPalindromicNumber.java)
- [TheKthFactorOfN](maths/TheKthFactorOfN.java)
- [ThreeConsecutiveOdds](maths/ThreeConsecutiveOdds.java)

## Bit Manipulation

_XOR tricks (pairs cancel out), counting bits, prefix XOR_

- [CountingBits](bitmanipulation/CountingBits.java)
- [duplicateNumbersXOR](bitmanipulation/duplicateNumbersXOR.java)
- [FindTheOriginalArrayOfPrefixXor](bitmanipulation/FindTheOriginalArrayOfPrefixXor.java)
- [FindTheXOROfNumbersWhichAppearTwice](bitmanipulation/FindTheXOROfNumbersWhichAppearTwice.java)
- [findXorOfEveryIndex](bitmanipulation/findXorOfEveryIndex.java)
- [NumberOfStepsToReduceANumberToZero](bitmanipulation/NumberOfStepsToReduceANumberToZero.java)
- [SingleNumber](bitmanipulation/SingleNumber.java)
- [SingleNumber2](bitmanipulation/SingleNumber2.java)
- [singleNumber3](bitmanipulation/singleNumber3.java)

## Arrays

_Kadane, Moore voting, leaders, missing/duplicate numbers, rotation, in-place index marking_

- [AlternatePositiveAndNegativeNumbers](arrays/AlternatePositiveAndNegativeNumbers.java)
- [ArrayDuplicates](arrays/ArrayDuplicates.java)
- [ArrayLeaders](arrays/ArrayLeaders.java)
- [BestTimeToBuyAndSellStock](arrays/BestTimeToBuyAndSellStock.java)
- [BestTimeToBuyAndSellStockII](arrays/BestTimeToBuyAndSellStockII.java)
- [CheckIfArrayIsSorted](arrays/CheckIfArrayIsSorted.java)
- [CheckIfArrayIsSortedAndRotated](arrays/CheckIfArrayIsSortedAndRotated.java)
- [FacingTheSun](arrays/FacingTheSun.java)
- [FindAllNumbersDisappearedInAnArray](arrays/FindAllNumbersDisappearedInAnArray.java)
- [FirstMissingPositive](arrays/FirstMissingPositive.java)
- [Hindex](arrays/Hindex.java)
- [IncreasingTripletSubsequence](arrays/IncreasingTripletSubsequence.java)
- [MajorityElement](arrays/MajorityElement.java)
- [MaxConsecutiveOnes](arrays/MaxConsecutiveOnes.java)
- [MaximumGap](arrays/MaximumGap.java)
- [MaximumSubarray](arrays/MaximumSubarray.java)
- [MissingAndRepeating](arrays/MissingAndRepeating.java)
- [MissingNumbers](arrays/MissingNumbers.java)
- [RemoveOneElementToMakeTheArrayStrictlyIncreasing](arrays/RemoveOneElementToMakeTheArrayStrictlyIncreasing.java)
- [roatateArray](arrays/roatateArray.java)
- [SummaryRanges](arrays/SummaryRanges.java)

## Prefix Sum + HashMap

_Subarray sum = K / divisible by K: store prefix sums (or remainders) in a map_

- [contiguousArray](prefixsum/contiguousArray.java)
- [ContinuousSubarraySum](prefixsum/ContinuousSubarraySum.java)
- [FindPivotIndex](prefixsum/FindPivotIndex.java)
- [LongestSubArrayWithSumK](prefixsum/LongestSubArrayWithSumK.java)
- [PartitionArrayIntoThreePartsWithEqualSum](prefixsum/PartitionArrayIntoThreePartsWithEqualSum.java)
- [ProductOfArrayExceptSelf](prefixsum/ProductOfArrayExceptSelf.java)
- [SubarraySumEqualsK](prefixsum/SubarraySumEqualsK.java)
- [SubarraySumsDivisiblebyK](prefixsum/SubarraySumsDivisiblebyK.java)

## Two Pointers

_Sorted-array pair/triplet sums, in-place removal, reversing, merging_

- [ContainerWithMostWater](twopointers/ContainerWithMostWater.java)
- [IsSubsequence](twopointers/IsSubsequence.java)
- [KthElementOfTwoArrays](twopointers/KthElementOfTwoArrays.java)
- [MaxNumberOfKSumPairs](twopointers/MaxNumberOfKSumPairs.java)
- [MergeSortedArray](twopointers/MergeSortedArray.java)
- [MergeStringsAlternately](twopointers/MergeStringsAlternately.java)
- [MoveZeros](twopointers/MoveZeros.java)
- [RemoveDuplicatesFromSortedArray](twopointers/RemoveDuplicatesFromSortedArray.java)
- [RemoveElement](twopointers/RemoveElement.java)
- [ReverseArrayOfChar](twopointers/ReverseArrayOfChar.java)
- [ReverseString](twopointers/ReverseString.java)
- [ReverseVowelsOfAString](twopointers/ReverseVowelsOfAString.java)
- [SquaresOfASortedArray](twopointers/SquaresOfASortedArray.java)
- [SumPairClosestTok](twopointers/SumPairClosestTok.java)
- [ThreeSum](twopointers/ThreeSum.java)
- [ThreeSumClosest](twopointers/ThreeSumClosest.java)
- [ValidPalindrome](twopointers/ValidPalindrome.java)

## Sliding Window

_Fixed and variable windows, "at most K" tricks, monotonic deque for window max_

- [BinarySubarraysWithSum](slidingwindow/BinarySubarraysWithSum.java)
- [CountCompleteSubarraysInAnArray](slidingwindow/CountCompleteSubarraysInAnArray.java)
- [CountNumberOfNiceSubarrays](slidingwindow/CountNumberOfNiceSubarrays.java)
- [CountOccurencesOfAnagrams](slidingwindow/CountOccurencesOfAnagrams.java)
- [CountVowelSubstringsOfAString](slidingwindow/CountVowelSubstringsOfAString.java)
- [FirstNegativeInEveryWindowOfSizeK](slidingwindow/FirstNegativeInEveryWindowOfSizeK.java)
- [FruitIntoBaskets](slidingwindow/FruitIntoBaskets.java)
- [GrumpyBookstoreOwner](slidingwindow/GrumpyBookstoreOwner.java)
- [LengthOfLongestSubarrayWithAtMostKFrequency](slidingwindow/LengthOfLongestSubarrayWithAtMostKFrequency.java)
- [LongestKUniqueCharactersSubstring](slidingwindow/LongestKUniqueCharactersSubstring.java)
- [LongestNiceSubarray](slidingwindow/LongestNiceSubarray.java)
- [LongestRepeatingCharacterReplacement](slidingwindow/LongestRepeatingCharacterReplacement.java)
- [LongestSubarrayOf1sAfterDeletingOneElement](slidingwindow/LongestSubarrayOf1sAfterDeletingOneElement.java)
- [LongestSubstringWithAtMostKDistinctCharacters](slidingwindow/LongestSubstringWithAtMostKDistinctCharacters.java)
- [LongestSubstringWithoutRepeatingCharacters](slidingwindow/LongestSubstringWithoutRepeatingCharacters.java)
- [MaxConsecutiveOnesIII](slidingwindow/MaxConsecutiveOnesIII.java)
- [MaximumAverageSubarrayI](slidingwindow/MaximumAverageSubarrayI.java)
- [MaximumErasureValue](slidingwindow/MaximumErasureValue.java)
- [MaximumNumberOfVowelsInASubstringofGivenLength](slidingwindow/MaximumNumberOfVowelsInASubstringofGivenLength.java)
- [MaximumPointsYouCanObtainFromCards](slidingwindow/MaximumPointsYouCanObtainFromCards.java)
- [MinimumSizeSubarraySum](slidingwindow/MinimumSizeSubarraySum.java)
- [MinimumWindowSubstring](slidingwindow/MinimumWindowSubstring.java)
- [NumberOfSubstringsContainingAllThreeCharacters](slidingwindow/NumberOfSubstringsContainingAllThreeCharacters.java)
- [PermutationInString](slidingwindow/PermutationInString.java)
- [ShortestSubarrayWithSumAtLeastK](slidingwindow/ShortestSubarrayWithSumAtLeastK.java)
- [SlidingWindowMaximum](slidingwindow/SlidingWindowMaximum.java)
- [SubarrayProductLessThanK](slidingwindow/SubarrayProductLessThanK.java)
- [SubarraysWithKDifferentIntegers](slidingwindow/SubarraysWithKDifferentIntegers.java)

## Hashing

_Frequency maps, anagrams, isomorphic mappings, custom HashMap implementations_

- [Anagram](hashing/Anagram.java)
- [ContainsDuplicate](hashing/ContainsDuplicate.java)
- [ContainsDuplicateII](hashing/ContainsDuplicateII.java)
- [CountNumberOfBadPairs](hashing/CountNumberOfBadPairs.java)
- [CustomHashmap](hashing/CustomHashmap.java)
- [DetermineIfTwoStringsAreClose](hashing/DetermineIfTwoStringsAreClose.java)
- [GroupAnagrams](hashing/GroupAnagrams.java)
- [HighestOccuringCharacter](hashing/HighestOccuringCharacter.java)
- [Intersection0fTwoArrays](hashing/Intersection0fTwoArrays.java)
- [IsAnagram](hashing/IsAnagram.java)
- [IsomorphicStrings](hashing/IsomorphicStrings.java)
- [LongestConsecutiveSequence](hashing/LongestConsecutiveSequence.java)
- [Myhash](hashing/Myhash.java)
- [OptimalPartitionOfString](hashing/OptimalPartitionOfString.java)
- [RansomNote](hashing/RansomNote.java)
- [twoSum](hashing/twoSum.java)
- [UniqueNumberOfOccurrences](hashing/UniqueNumberOfOccurrences.java)
- [WordPattern](hashing/WordPattern.java)

## Strings

_Parsing, reversing words, prefixes, compression, string building_

- [CapitalizeTheTitle](strings/CapitalizeTheTitle.java)
- [CountAndSay](strings/CountAndSay.java)
- [FindTheIndexOfTheFirstOccurrenceInString](strings/FindTheIndexOfTheFirstOccurrenceInString.java)
- [LengthOfLastWord](strings/LengthOfLastWord.java)
- [LongestCommonPrefix](strings/LongestCommonPrefix.java)
- [ReverseWords](strings/ReverseWords.java)
- [ReverseWordsInString](strings/ReverseWordsInString.java)
- [RotateString](strings/RotateString.java)
- [SentenceSimilarityIII](strings/SentenceSimilarityIII.java)
- [StringCompression](strings/StringCompression.java)
- [StringReverse](strings/StringReverse.java)
- [SumOfDigitsOfStringAfterConvert](strings/SumOfDigitsOfStringAfterConvert.java)

## Binary Search

_Classic search, rotated arrays, mountain arrays, binary search on the answer_

- [AggressiveCows](binarysearch/AggressiveCows.java)
- [CapacityToShipPackagesWithinDDays](binarysearch/CapacityToShipPackagesWithinDDays.java)
- [FindFirstAndLastPositionOfElementInSortedArray](binarysearch/FindFirstAndLastPositionOfElementInSortedArray.java)
- [FindInMountainArray](binarysearch/FindInMountainArray.java)
- [FindKthRotation](binarysearch/FindKthRotation.java)
- [FindMinimumInRotatedSortedArray](binarysearch/FindMinimumInRotatedSortedArray.java)
- [FindSmallestLetterGreaterThanTarget](binarysearch/FindSmallestLetterGreaterThanTarget.java)
- [FindTheSmallestDivisorGivenAThreshold](binarysearch/FindTheSmallestDivisorGivenAThreshold.java)
- [FloorInASortedArray](binarysearch/FloorInASortedArray.java)
- [InfiniteArray](binarysearch/InfiniteArray.java)
- [KokoEatingBananas](binarysearch/KokoEatingBananas.java)
- [KthMissingPositiveNumber](binarysearch/KthMissingPositiveNumber.java)
- [LeftMostAndRightMostIndex](binarysearch/LeftMostAndRightMostIndex.java)
- [MedianOfTwoSortedArrays](binarysearch/MedianOfTwoSortedArrays.java)
- [MinimumNumberOfDaysToMakeMBouquets](binarysearch/MinimumNumberOfDaysToMakeMBouquets.java)
- [NumberOfOccurrence](binarysearch/NumberOfOccurrence.java)
- [PeakIndexInAMountainArray](binarysearch/PeakIndexInAMountainArray.java)
- [SearchA2DMatrix](binarysearch/SearchA2DMatrix.java)
- [SearchA2DMatrixII](binarysearch/SearchA2DMatrixII.java)
- [SearchInRotatedSortedArray](binarysearch/SearchInRotatedSortedArray.java)
- [SearchInsertPosition](binarysearch/SearchInsertPosition.java)
- [SplitArrayLargestSum](binarysearch/SplitArrayLargestSum.java)
- [SuccessfulPairsOfSpellsAndPotions](binarysearch/SuccessfulPairsOfSpellsAndPotions.java)

## Linked List

_Dummy node, slow/fast pointers, reversal, cycle detection, merging_

- [AddTwoNumbers](linkedlist/AddTwoNumbers.java)
- [CopyListWithRandomPointer](linkedlist/CopyListWithRandomPointer.java)
- [DeleteNodeInLinkedList](linkedlist/DeleteNodeInLinkedList.java)
- [DeleteTheMiddleNodeOfALinkedList](linkedlist/DeleteTheMiddleNodeOfALinkedList.java)
- [IntersectionOfTwoLinkedLists](linkedlist/IntersectionOfTwoLinkedLists.java)
- [LinkedListCycle](linkedlist/LinkedListCycle.java)
- [LinkedListCycleII](linkedlist/LinkedListCycleII.java)
- [MaximumTwinSumOfALinkedList](linkedlist/MaximumTwinSumOfALinkedList.java)
- [MergeLists](linkedlist/MergeLists.java)
- [MergeTwoSortedLists](linkedlist/MergeTwoSortedLists.java)
- [MiddleOfLinkedList](linkedlist/MiddleOfLinkedList.java)
- [MiddleOfTheLinkedList](linkedlist/MiddleOfTheLinkedList.java)
- [OddEvenLinkedList](linkedlist/OddEvenLinkedList.java)
- [PalindromeLinkedList](linkedlist/PalindromeLinkedList.java)
- [PartitionList](linkedlist/PartitionList.java)
- [RemoveDuplicatesFromSortedList](linkedlist/RemoveDuplicatesFromSortedList.java)
- [RemoveDuplicatesFromSortedListII](linkedlist/RemoveDuplicatesFromSortedListII.java)
- [RemoveLinkedListElements](linkedlist/RemoveLinkedListElements.java)
- [RemoveNthNodeFromEndOfList](linkedlist/RemoveNthNodeFromEndOfList.java)
- [ReorderList](linkedlist/ReorderList.java)
- [ReverseLinkedList](linkedlist/ReverseLinkedList.java)
- [ReverseLinkedListII](linkedlist/ReverseLinkedListII.java)
- [RotateList](linkedlist/RotateList.java)
- [SinglyLinkedList](linkedlist/SinglyLinkedList.java)
- [SplitLinkedListInParts](linkedlist/SplitLinkedListInParts.java)

## Stack & Monotonic Stack

_Parentheses, expression evaluation, next greater/smaller, histogram problems_

- [AsteroidCollision](stack/AsteroidCollision.java)
- [BasicCalculator](stack/BasicCalculator.java)
- [CarFleet](stack/CarFleet.java)
- [DailyTemperatures](stack/DailyTemperatures.java)
- [DecodeString](stack/DecodeString.java)
- [EvaluateReversePolishNotation](stack/EvaluateReversePolishNotation.java)
- [LargestRectangleInHistogram](stack/LargestRectangleInHistogram.java)
- [LongestValidParentheses](stack/LongestValidParentheses.java)
- [MaximalRectangle](stack/MaximalRectangle.java)
- [MinStack](stack/MinStack.java)
- [NearestSmallerElement](stack/NearestSmallerElement.java)
- [NextGreaterElementI](stack/NextGreaterElementI.java)
- [NextGreaterElementII](stack/NextGreaterElementII.java)
- [OnlineStockSpan](stack/OnlineStockSpan.java)
- [RemoveKDigits](stack/RemoveKDigits.java)
- [RemovingStarsFromAString](stack/RemovingStarsFromAString.java)
- [SimplifyPath](stack/SimplifyPath.java)
- [SumOfSubarrayMinimums](stack/SumOfSubarrayMinimums.java)
- [SumOfSubarrayRanges](stack/SumOfSubarrayRanges.java)
- [TheCelebrityProblem](stack/TheCelebrityProblem.java)
- [TrappingRainWater](stack/TrappingRainWater.java)
- [validParenthesis](stack/validParenthesis.java)

## Queue & Deque

_Queue design, simulation with queues, sliding time windows_

- [DesignCircularQueue](queue/DesignCircularQueue.java)
- [Dota2Senate](queue/Dota2Senate.java)
- [MovingAverageFromDataStream](queue/MovingAverageFromDataStream.java)
- [NumberOfRecentCalls](queue/NumberOfRecentCalls.java)

## Heap / Priority Queue

_Top K, Kth largest, frequency sorting, greedy with a heap_

- [KthLargestElementInAnArray](heap/KthLargestElementInAnArray.java)
- [MaximumPerformanceOfATeam](heap/MaximumPerformanceOfATeam.java)
- [MinimumCostOfRopes](heap/MinimumCostOfRopes.java)
- [SortArrayByIncreasingFrequency](heap/SortArrayByIncreasingFrequency.java)
- [SortCharactersByFrequency](heap/SortCharactersByFrequency.java)
- [TopKFrequentElements](heap/TopKFrequentElements.java)

## Greedy

_Local best choice: cookies, jump game, gas station, job sequencing, knapsack_

- [AssignCookies](greedy/AssignCookies.java)
- [Candy](greedy/Candy.java)
- [FractionalKnapsack](greedy/FractionalKnapsack.java)
- [GasStation](greedy/GasStation.java)
- [JobSequencingProblem](greedy/JobSequencingProblem.java)
- [JumpGame](greedy/JumpGame.java)
- [JumpGameII](greedy/JumpGameII.java)
- [LemonadeChange](greedy/LemonadeChange.java)
- [MaximumUnitsOnATruck](greedy/MaximumUnitsOnATruck.java)
- [ShortestJobFirst](greedy/ShortestJobFirst.java)
- [ValidParenthesisString](greedy/ValidParenthesisString.java)

## Intervals

_Sort by start or end, then merge, insert, or count overlaps_

- [InsertInterval](intervals/InsertInterval.java)
- [MergeIntervals](intervals/MergeIntervals.java)
- [MinimumNumberOfArrowsToBurstBalloons](intervals/MinimumNumberOfArrowsToBurstBalloons.java)
- [MinimumPlatforms](intervals/MinimumPlatforms.java)
- [NmeetingsInOneRoom](intervals/NmeetingsInOneRoom.java)
- [NonoverlappingIntervals](intervals/NonoverlappingIntervals.java)

## Binary Trees & BST

_Traversals (pre/in/post/level), DFS vs BFS, height-based checks, BST basics_

- [AverageOfLevelsInBinaryTree](trees/AverageOfLevelsInBinaryTree.java)
- [BalancedBinaryTree](trees/BalancedBinaryTree.java)
- [BinaryTreeInorderTraversal](trees/BinaryTreeInorderTraversal.java)
- [BinaryTreeLevelOrderTraversal](trees/BinaryTreeLevelOrderTraversal.java)
- [BinaryTreePostorderTraversal](trees/BinaryTreePostorderTraversal.java)
- [BinaryTreePreorderTraversal](trees/BinaryTreePreorderTraversal.java)
- [BinaryTreeRightSideView](trees/BinaryTreeRightSideView.java)
- [BinaryTrees](trees/BinaryTrees.java)
- [BinaryTreeZigzagLevelOrderTraversal](trees/BinaryTreeZigzagLevelOrderTraversal.java)
- [BST](trees/BST.java)
- [MaximumDepthOfBinaryTree](trees/MaximumDepthOfBinaryTree.java)
- [PathSum](trees/PathSum.java)
- [SameTree](trees/SameTree.java)
- [SymmetricTree](trees/SymmetricTree.java)

## Graphs

_BFS template, grid DFS/BFS (islands)_

- [BFS](graphs/BFS.java)
- [NumberOfIslands](graphs/NumberOfIslands.java)

## Dynamic Programming

_Recurrence, then memo, then tabulation, then O(1) space_

- [ClimbingStairs](dynamicprogramming/ClimbingStairs.java)

## Java Concepts (not DSA)

_Garbage collection / finalize demo, Vector basics_

- [test](javaconcepts/test.java)
- [VectorExample](javaconcepts/VectorExample.java)

