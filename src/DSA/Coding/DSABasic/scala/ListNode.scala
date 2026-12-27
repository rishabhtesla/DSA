package DSA.Coding.DSABasic.scala

/**
 * Mutable singly linked-list node shared by P61-P76.
 *
 * Scala collections are immutable by default, but linked-list problems
 * rewire existing nodes, so these two fields are intentionally `var`s.
 */
class ListNode(var value: Int = 0, var next: ListNode = null)
