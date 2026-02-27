/// ### From Best Effort to Causal Order Reliable Broadcast

/// This is the first programming assignment where you will have to build and reuse multiple components.  
/// Starting bottom-up, you will first have to implement _best effort broadcast_, then _reliable broadcast_ and finally _causal order reliable broadcast_.  
/// Mind that passing each component check will give you a **partial** grade and therefore you will need to pass **all** checks to get the full grade for this programming assignment.

/// **Things to Remember**:  
/// 1. Some components such as `PerfectLink`, `Network` and `Timer` are already provided. No need to implement them.  
/// 2. Execute the imports defined below **before** compiling your component implementations.  
/// 3. We recommend making use of the component state and internal messages we have provided, if any, to complete the implementation logic.  
/// 4. You can always print messages to the output log, from within handlers to see what happens during the simulation. e.g. `println(s"Process $self delivers message $msg");`  
/// 5. Remember that during the simulation check you can print and observe the simulation time, i.e. with `System.currentTimeMillis()`.  
/// 5. Do not forget to run the checker code block after each component implementation to ensure that all properties are satisfied before exporting and submitting the notebook.  

/// Good luck! :)

package se.kth.edx.id2203.templates

import se.kth.edx.id2203.core.ExercisePrimitives._
import se.kth.edx.id2203.core.Ports._
import se.kth.edx.id2203.templates.WaitingCRB._
import se.kth.edx.id2203.validation._
import se.sics.kompics.network._
import se.sics.kompics.sl.{ Init, _ }
import se.sics.kompics.{ ComponentDefinition => _, Port => _, _ }

import scala.collection.immutable.Set
import scala.collection.mutable
import scala.collection.mutable._

/// ### Part I: Best-Effort Broadcast
//{"gradingToken":[45,45,45,45,45,66,69,71,73,78,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10,86,101,114,115,105,111,110,58,32,66,67,80,71,32,118,49,46,53,53,10,10,104,81,73,77,65,57,79,116,77,118,84,69,98,74,49,102,65,82,65,65,106,108,84,71,78,47,80,75,90,86,72,115,101,67,97,90,43,111,97,82,97,47,118,86,55,99,108,49,51,110,75,56,114,97,47,102,77,55,90,104,73,104,120,57,10,113,99,79,73,113,78,87,52,82,119,89,70,106,79,78,70,102,118,121,66,102,71,76,113,105,101,118,81,76,43,98,75,75,114,71,82,100,101,71,57,85,84,111,66,115,49,43,47,84,75,109,122,77,114,120,55,81,105,101,51,74,54,121,55,10,71,55,97,99,122,97,68,102,68,109,49,104,79,111,108,57,76,117,108,105,113,122,118,105,77,119,88,85,78,78,120,67,70,48,117,56,69,52,51,69,119,69,87,104,97,80,107,67,103,67,106,105,73,118,47,77,71,72,51,111,52,108,53,73,10,50,57,57,49,74,101,71,73,43,104,75,76,78,72,53,66,100,48,118,107,97,103,86,110,84,120,86,65,90,76,101,51,103,88,57,84,72,106,107,48,74,111,54,105,109,101,76,89,54,109,77,99,97,101,113,52,104,77,73,87,52,78,105,57,10,111,72,80,83,111,66,107,105,99,105,87,113,86,67,114,71,99,112,69,117,116,112,78,72,83,83,80,69,110,101,116,71,65,86,122,74,48,117,83,90,120,50,99,113,43,118,87,109,101,115,80,79,90,49,104,56,78,77,79,117,105,43,79,104,10,117,76,65,88,71,102,55,56,85,76,71,74,118,113,102,120,85,49,78,119,97,101,65,83,66,72,90,65,108,116,102,109,51,56,72,48,81,72,82,113,80,87,74,77,77,75,119,71,84,53,43,77,71,56,121,114,79,121,87,112,79,90,101,108,10,74,122,101,112,77,52,43,47,69,77,80,115,47,120,90,55,90,97,80,110,87,111,101,77,105,53,72,80,66,68,89,83,57,100,121,84,105,103,116,90,87,89,89,89,117,121,83,97,121,76,70,83,52,75,83,111,120,104,86,55,115,112,69,116,10,73,87,73,108,67,84,54,48,100,80,68,109,106,55,55,116,109,110,82,86,109,70,100,65,83,117,97,87,99,118,67,90,115,101,105,83,54,70,119,102,68,121,85,56,77,77,111,113,114,99,110,50,76,53,65,103,77,111,111,80,55,79,102,120,10,111,82,98,112,79,57,112,55,72,116,98,85,114,108,57,120,80,50,88,52,43,105,76,48,103,119,99,77,110,84,71,102,119,122,43,70,73,73,82,75,70,119,119,81,108,108,90,68,90,77,113,97,89,66,78,114,54,114,72,70,78,57,90,47,10,108,101,90,102,49,85,103,75,68,49,113,47,105,119,98,84,54,47,112,98,81,121,97,109,99,67,49,83,53,102,74,98,54,52,52,98,54,122,54,52,54,67,99,52,118,121,85,104,88,108,114,80,99,78,54,50,75,75,118,113,51,47,109,119,10,88,50,50,65,80,76,116,101,57,72,85,110,103,113,106,97,83,103,57,103,106,73,53,72,70,118,99,111,105,76,65,69,110,122,73,120,102,83,76,70,75,65,75,102,55,71,79,98,86,112,110,99,115,118,85,80,113,49,47,69,82,47,84,83,10,119,65,48,66,109,65,100,77,102,117,81,75,55,55,69,77,71,57,117,75,43,110,97,50,121,67,82,79,107,100,112,110,112,69,102,76,115,52,104,76,79,48,85,113,117,76,51,100,107,115,122,100,49,105,74,121,51,72,108,109,74,87,118,107,10,102,90,86,114,71,119,98,112,121,111,104,69,101,97,103,68,43,111,76,87,98,70,89,48,68,57,56,112,73,82,120,67,117,53,87,47,118,100,106,116,57,80,107,71,84,78,97,73,70,43,111,43,75,65,79,112,68,119,111,119,117,113,56,82,10,108,65,56,73,115,65,89,119,54,119,87,103,81,82,113,47,114,51,107,76,68,83,51,83,107,99,51,52,81,97,114,99,110,51,79,79,118,84,56,71,72,76,74,70,54,122,116,107,50,111,108,98,74,98,85,52,106,48,118,120,67,54,113,85,10,79,82,119,105,84,72,102,65,77,72,68,56,116,52,116,99,80,73,67,84,85,57,119,87,104,87,84,110,55,55,49,118,105,115,79,114,100,72,120,121,110,43,97,68,56,115,66,106,69,49,119,66,110,120,89,120,50,116,67,109,105,69,110,100,10,97,57,109,84,55,87,87,121,67,100,77,84,109,55,67,69,102,106,120,101,10,61,84,52,100,108,10,45,45,45,45,45,69,78,68,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10]}

/// A Best-Effort Broadcast Abstraction (BEB), in Kompics terms, is a component that **provides** the following port _(already imported in the notebook)_.

/// ```
/// class BestEffortBroadcast extends Port {
/// indication[BEB_Deliver];
/// request[BEB_Broadcast];
/// }
/// ```
/// 
/// A **BEB** component should request `BEB_Broadcast` and indicate `BEB_Deliver` events as defined below:
///
/// ```
/// case class BEB_Deliver(source: Address, payload: KompicsEvent) extends KompicsEvent;
/// case class BEB_Broadcast(payload: KompicsEvent) extends KompicsEvent;
/// ```
///
/// As you have already learnt from the course lectures, Best-Effort Broadcast should satisfy the following properties:
///
/// 1.  **Validity**: _If a correct process broadcasts a message m, then every correct process eventually delivers m._
/// 2.  **No duplication**: _No message is delivered more than once._
/// 3.  **No creation**: _If a process delivers a message m with sender s, then m was previously broadcast by process s._
/// 
/// HINT: The recommended algorithm to use in this assignment is _Basic Broadcast_ and is described in the following [document](https://d37djvu3ytnwxt.cloudfront.net/assets/courseware/v1/a91e7d1ac75367325c1efd101a9e2138/asset-v1:KTHx+ID2203.1x+2016T3+type@asset+block/basicbroadcast.pdf) in the respective lecture.
class BasicBroadcast(init: Init[BasicBroadcast]) extends ComponentDefinition {

  //BasicBroadcast Subscriptions
  val pLink = requires[PerfectLink];
  val beb = provides[BestEffortBroadcast];

  //BasicBroadcast Component State and Initialization
  val (self, topology) = init match {
    case Init(s: Address, t: Set[Address] @unchecked) => (s, t)
  };

  //BasicBroadcast Event Handlers
  beb uponEvent {
    case x: BEB_Broadcast => {
        /* WRITE YOUR CODE HERE */
        for(q <- topology){

          trigger(PL_Send(q,x)->pLink)


        }


    }
  }

  pLink uponEvent {
    case PL_Deliver(src, BEB_Broadcast(payload)) => {
        /* WRITE YOUR CODE HERE */

  trigger(BEB_Deliver(src, payload) -> beb)    }
  }
}

/// ### Part II: Reliable Broadcast
//{"gradingToken":[45,45,45,45,45,66,69,71,73,78,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10,86,101,114,115,105,111,110,58,32,66,67,80,71,32,118,49,46,53,53,10,10,104,81,73,77,65,57,79,116,77,118,84,69,98,74,49,102,65,82,65,65,103,55,77,65,80,104,102,81,106,49,103,86,85,75,47,76,112,70,107,118,114,56,67,77,109,117,113,88,56,77,103,74,121,90,106,56,57,72,43,98,110,113,101,47,10,109,74,48,114,80,54,49,97,111,121,121,84,107,74,47,67,83,65,77,116,84,79,78,105,72,70,109,103,43,82,99,75,65,109,87,108,118,73,50,81,47,43,69,80,51,65,87,55,85,112,113,54,119,50,57,104,119,48,48,75,122,52,103,52,10,98,84,120,101,71,78,48,102,102,103,104,106,82,105,84,110,66,104,78,90,82,104,113,83,112,75,97,73,108,105,118,112,73,85,100,75,70,55,71,108,48,74,77,111,110,77,85,111,48,87,70,106,65,114,70,65,119,105,43,50,65,110,104,98,10,102,102,86,85,90,86,71,103,78,107,115,103,71,115,83,85,67,75,90,74,77,51,55,111,77,51,47,119,90,104,67,122,65,80,99,87,74,49,105,113,111,105,119,89,122,120,74,103,73,51,51,89,73,116,112,56,73,115,70,81,113,80,48,117,10,86,50,85,118,99,85,87,88,55,80,85,65,84,57,76,106,122,83,118,69,99,100,75,116,87,77,47,118,107,76,43,107,79,66,67,101,87,74,43,121,109,77,76,78,106,119,69,87,119,72,71,115,104,112,106,121,51,99,107,90,122,121,108,66,10,65,68,67,50,103,68,89,81,108,72,66,122,47,78,108,100,51,82,105,102,75,103,103,51,120,67,102,100,112,53,106,101,52,79,86,71,109,86,65,88,103,71,117,49,108,121,82,68,90,67,98,85,51,117,77,74,77,103,83,82,81,50,66,82,10,112,100,71,122,43,85,90,111,121,65,99,110,81,84,69,68,110,99,50,57,98,122,77,89,57,100,109,68,84,49,68,109,67,84,86,112,99,49,53,88,118,80,82,57,48,47,54,73,115,73,71,53,87,76,115,113,72,77,113,111,97,110,75,99,10,107,104,87,67,55,90,88,82,90,102,88,107,105,102,103,100,88,71,113,105,74,84,86,53,86,105,107,50,74,70,84,75,78,121,116,83,43,48,54,114,79,56,99,110,87,86,66,86,112,116,88,83,122,115,57,115,99,97,87,82,78,43,82,43,10,107,122,104,78,72,86,107,51,108,111,76,114,87,111,69,57,74,49,98,74,109,84,80,111,121,101,104,68,112,103,122,69,119,72,49,99,76,53,50,114,103,49,114,72,103,88,110,47,114,88,78,104,85,84,88,48,115,71,67,119,107,67,56,70,10,118,57,120,108,106,108,113,88,65,115,81,81,81,101,103,97,55,81,69,76,90,107,100,117,121,101,50,111,83,115,105,119,65,51,86,67,73,114,82,106,85,99,102,117,122,99,83,48,69,82,65,119,118,103,99,74,83,111,116,80,50,111,117,70,10,65,118,108,53,65,85,112,116,86,55,79,109,100,54,108,86,68,88,51,109,105,89,47,111,55,43,115,105,103,73,85,116,87,86,81,101,51,117,98,122,83,122,110,109,119,50,82,57,69,122,121,71,86,85,68,47,113,73,51,78,55,99,118,83,10,119,67,111,66,48,108,67,82,97,89,109,70,100,76,80,65,68,48,121,85,72,119,78,56,104,86,56,43,69,106,74,117,52,47,107,86,43,76,116,69,107,90,88,102,102,99,57,87,100,66,49,82,100,104,66,51,121,109,80,116,85,103,72,116,10,50,55,88,68,71,114,121,97,111,122,72,89,49,107,121,103,75,52,108,116,49,107,86,115,74,76,83,112,108,85,82,115,100,97,86,114,85,81,90,115,113,107,66,121,107,109,116,106,105,86,97,79,72,70,75,105,57,103,88,72,115,104,77,90,10,73,72,98,72,49,115,67,82,113,78,110,67,49,103,56,48,103,120,98,82,98,109,118,57,65,67,53,47,76,75,108,89,76,87,87,55,120,70,69,72,120,84,73,70,66,47,66,77,110,103,115,43,120,52,89,104,90,57,50,68,100,50,79,50,10,54,85,98,83,120,119,105,115,50,71,113,68,74,105,120,117,106,43,50,82,108,72,97,75,66,65,75,114,57,114,76,121,120,82,101,102,119,121,113,47,73,121,72,90,52,51,122,73,111,81,82,89,54,105,114,43,89,104,122,68,109,81,104,101,10,55,48,79,97,72,118,107,71,74,47,48,79,111,72,117,74,53,114,89,76,72,56,49,107,82,70,57,97,70,113,57,110,119,87,56,99,87,120,67,67,109,80,88,111,97,56,90,75,114,112,90,47,82,68,53,111,113,89,65,61,10,61,101,121,81,106,10,45,45,45,45,45,69,78,68,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10]}

/// A Reliable Broadcast Abstraction (RB), in Kompics terms, is a component that **provides** the following port _(already imported in the notebook)_.

/// ```
/// class ReliableBroadcast extends Port {
/// indication[RB_Deliver];
/// request[RB_Broadcast];
/// }
/// ```
/// 
/// An **RB** component should request `RB_Broadcast` and indicate `RB_Deliver` events, as defined below:
/// 
/// ```
/// case class RB_Deliver(source: Address, payload: KompicsEvent) extends KompicsEvent;
/// case class RB_Broadcast(payload: KompicsEvent) extends KompicsEvent;
/// ```
/// 
/// As you have already learnt from the course lectures, Reliable Broadcast adds the `Agreement` property into the already existing properties of Best-Effort Broadcast:
/// 
/// 1.  Validity: _If a correct process broadcasts a message m, then every correct process eventually delivers m._
/// 2.  No duplication: _No message is delivered more than once._
/// 3.  No creation: _If a process delivers a message m with sender s, then m was previously broadcast by process s._
/// 4.  **Agreement**: _If a message m is delivered by some correct process, then m is eventually delivered by every correct process._
/// 
/// HINT: The recommended algorithm to use in this assignment is _Eager Reliable Broadcast_ and is described in page 2 within the following [document](https://d37djvu3ytnwxt.cloudfront.net/assets/courseware/v1/6c144fd806b3568f6e2c5d7d03e27a29/asset-v1:KTHx+ID2203.1x+2016T3+type@asset+block/reliablebroadcast.pdf) in the respective lecture.
/// 
/// **Mind that, to complete this part, you will first have to implement and test Best-Effort Broadcast, defined above.**
class EagerReliableBroadcast(init: Init[EagerReliableBroadcast]) extends ComponentDefinition {
  //EagerReliableBroadcast Subscriptions
  val beb = requires[BestEffortBroadcast];
  val rb = provides[ReliableBroadcast];

  //EagerReliableBroadcast Component State and Initialization
  val self = init match {
    case Init(s: Address) => s
  };
  val delivered = mutable.Set[KompicsEvent]();

  //EagerReliableBroadcast Event Handlers
  rb uponEvent {
    case x @ RB_Broadcast(_) => {
        /* WRITE YOUR CODE HERE */
        trigger(BEB_Broadcast(x)->beb)
    }
  }

  beb uponEvent {
    case BEB_Deliver(src, y @ RB_Broadcast(payload)) => {
        /* WRITE YOUR CODE HERE */
        if(!delivered.contains(payload)){
          delivered += payload
          trigger(RB_Deliver(src,payload)-> rb)
          trigger(BEB_Broadcast(y)->beb)
        }
    }
  }
}

//Causal Reliable Broadcast
//Declare custom message types related to internal component implementation
object WaitingCRB {

  case class DataMessage(timestamp: VectorClock, payload: KompicsEvent) extends KompicsEvent;
}

/// ### Part III: Causal-Order Reliable Broadcast
//{"gradingToken":[45,45,45,45,45,66,69,71,73,78,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10,86,101,114,115,105,111,110,58,32,66,67,80,71,32,118,49,46,53,53,10,10,104,81,73,77,65,57,79,116,77,118,84,69,98,74,49,102,65,81,47,57,71,97,57,49,66,102,108,50,120,65,76,76,106,83,83,90,50,70,97,49,103,73,116,112,85,103,82,90,53,71,48,80,85,68,74,77,66,102,76,110,76,89,116,50,10,102,100,98,113,107,48,83,116,114,102,120,43,67,83,84,50,120,112,109,73,82,114,73,83,53,68,55,101,114,53,110,77,111,52,70,81,120,119,99,51,76,104,57,82,117,102,67,52,114,108,97,107,79,75,52,98,88,81,71,89,107,78,85,47,10,82,57,57,70,121,84,118,52,104,68,85,76,67,65,106,119,67,107,84,50,116,52,108,70,72,89,122,83,77,100,114,51,112,78,81,48,121,112,100,101,43,75,113,82,100,76,85,66,99,104,69,98,120,120,54,101,67,80,51,113,74,103,100,89,10,81,55,76,119,81,111,72,52,78,67,68,67,115,66,56,67,50,49,99,121,112,100,79,102,71,49,47,102,103,97,89,101,90,109,108,104,53,97,48,52,104,79,117,117,106,116,113,57,68,53,54,98,119,90,66,115,103,84,104,89,77,75,97,65,10,119,102,110,90,51,77,70,43,114,102,79,84,97,118,86,68,55,65,109,106,70,57,84,109,89,121,72,75,103,70,99,111,81,81,89,106,77,84,101,101,114,108,103,72,68,54,103,105,118,69,117,122,122,104,71,117,119,74,68,84,48,43,117,101,10,88,86,110,90,47,114,79,74,47,48,106,43,88,111,51,110,57,67,103,78,66,54,104,107,100,90,118,67,49,100,47,66,112,70,47,55,69,111,103,89,47,52,113,78,110,98,56,79,49,101,85,82,116,82,98,76,107,47,86,122,101,73,98,113,10,76,88,71,116,109,101,47,70,98,56,111,114,90,111,65,112,119,118,76,104,76,83,88,75,112,57,102,66,111,52,115,76,57,70,106,75,85,49,90,80,89,119,112,102,55,111,80,119,88,115,57,88,122,90,76,120,116,57,114,57,99,89,84,66,10,67,55,74,112,72,76,101,99,74,112,66,80,83,57,98,97,113,47,101,51,43,84,98,48,86,121,82,87,81,108,112,103,113,114,88,73,99,107,119,75,81,83,85,121,102,113,120,48,66,79,105,76,117,84,99,71,105,85,75,108,51,109,68,89,10,89,87,76,43,50,107,53,119,69,70,57,98,97,84,50,121,47,115,89,66,100,65,48,107,75,90,100,87,53,52,47,79,106,119,69,118,56,90,81,111,84,116,103,117,57,69,98,105,66,104,47,105,89,67,97,73,97,88,69,57,70,116,79,120,10,68,89,108,106,56,49,66,117,77,101,79,56,116,78,102,47,120,115,113,49,47,102,78,101,49,48,49,87,108,56,82,71,103,68,80,87,90,115,65,85,79,84,89,113,85,98,120,65,100,85,79,67,68,86,116,67,107,109,81,50,74,68,121,107,10,99,65,84,85,122,110,90,115,97,70,43,113,103,113,65,107,116,53,118,72,84,88,122,99,66,57,104,52,72,72,86,66,43,120,89,77,52,115,86,108,109,74,75,83,73,49,72,49,98,43,107,103,77,73,102,74,88,81,108,113,120,113,51,83,10,119,70,52,66,120,101,57,101,76,88,71,82,83,68,53,51,84,77,56,47,66,67,106,105,49,74,56,104,52,65,114,109,68,53,52,87,85,113,117,49,111,104,101,53,110,103,67,75,78,67,115,74,100,83,53,72,120,116,65,97,102,73,114,113,10,57,99,117,117,84,79,78,97,113,85,48,83,52,102,57,101,74,121,90,55,99,111,67,109,121,103,111,112,51,90,47,100,79,52,70,116,78,116,109,49,74,49,70,84,97,98,49,57,119,90,66,101,50,52,47,113,113,49,70,101,112,77,56,107,10,114,103,86,84,51,86,48,90,89,73,121,76,52,51,53,110,52,74,114,121,84,101,71,101,76,53,98,97,69,68,83,72,66,47,102,65,51,86,97,112,105,117,73,43,67,55,89,51,78,81,98,55,77,107,49,113,113,75,72,71,65,113,56,112,10,100,106,110,99,112,102,120,65,97,107,55,90,109,113,54,77,43,115,43,111,116,51,98,113,90,90,77,114,54,114,86,75,112,74,70,78,48,68,114,73,114,57,110,109,112,43,88,81,113,78,119,114,57,82,120,97,102,49,97,83,72,83,77,86,10,117,53,90,109,121,74,103,120,50,80,49,90,87,87,52,103,66,106,52,111,121,107,83,119,80,71,119,118,105,72,82,116,57,81,104,84,90,102,53,53,78,77,68,79,49,50,88,83,76,87,97,67,74,71,43,43,73,57,87,69,88,65,50,73,10,114,116,116,116,115,100,80,112,90,71,89,82,67,101,86,90,54,49,73,102,67,102,120,81,77,90,104,99,88,97,66,53,88,82,90,43,99,108,75,119,107,108,103,79,97,53,114,105,118,90,99,101,87,81,81,81,112,49,113,49,52,84,99,52,10,61,85,57,47,116,10,45,45,45,45,45,69,78,68,32,80,71,80,32,77,69,83,83,65,71,69,45,45,45,45,45,10]}
/// 
/// A Causal-Order Reliable Broadcast Abstraction (CRB), in Kompics terms, is a component that **provides** the following port _(already imported in the notebook)_.
/// 
/// ```
/// class CausalOrderReliableBroadcast extends Port {
///  indication[CRB_Deliver];
///  request[CRB_Broadcast];
/// }
/// ```
/// 
/// A **CRB** component should request `CRB_Broadcast` and indicate `CRB_Deliver` events, as defined below:
/// 
/// ```
/// case class CRB_Deliver(src: Address, payload: KompicsEvent) extends KompicsEvent;
/// case class CRB_Broadcast(payload: KompicsEvent) extends KompicsEvent;
/// ```
/// 
/// As you have already learnt from the course lectures, Causal-Order Reliable Broadcast adds the `Causal Delivery` property into the already existing properties of Reliable and Best-Effort Broadcast:
/// 
/// 1.  Validity: _If a correct process broadcasts a message m, then every correct process eventually delivers m._
/// 2.  No duplication: _No message is delivered more than once._
/// 3.  No creation: _If a process delivers a message m with sender s, then m was previously broadcast by process s._
/// 4.  Agreement: _If a message m is delivered by some correct process, then m is eventually delivered by every correct process._
/// 5.  **Causal delivery**: _For any message m1 that potentially caused a message m2, i.e., m1 → m2, no process delivers m2 unless it has already delivered m1._
/// 
/// HINT: The recommended algorithm to use in this assignment is _Waiting Causal Broadcast_ and is described in page 4 within the following [document](https://d37djvu3ytnwxt.cloudfront.net/assets/courseware/v1/f11d45d4cb0d9685c723dd00de427b8d/asset-v1:KTHx+ID2203.1x+2016T3+type@asset+block/causalbroadcast.pdf) in the respective lecture.
/// 
/// **Also mind, that to complete this part, you will first have to implement and test Best-Effort Broadcast and Reliable Broadcast, defined above.**
/// 
/// #### Working with Vector Clocks
/// 
/// We have already provided you a `VectorClock` data structure **(already imported)** to aid you with the algorithm implementation. You can briefly see the supported operations below:
/// 
/// ```
///  case class VectorClock(var vc: Map[Address, Int]) {
///   def inc(addr: Address) : Unit  //increases the clock corresponding to the address @addr provided
///   def set(addr: Address, value: Int) : Unit //sets the clock of @addr to @value
///   def <=(that: VectorClock): Boolean   //returns true if this vector clock instance is lower or equal to @that
///  }
///  object VectorClock {
///    def empty(topology: scala.Seq[Address]): VectorClock //generates a vector clock that has an initial clock value of 0 for each address in the @topology provided
///    def apply(that: VectorClock): VectorClock //copy constructor of a vector clock. E.g. if vc1 is a vector clock vc2 = VectorClock(vc1) is a copy of vc1
///  }
/// ```
/// 
/// In case you want to check the full implementation of the VectorClock, you can find it in our full published gist [here](https://gist.github.com/senorcarbone/5c960ee27a67ec8b6bd42c33303fdcd2).
class WaitingCRB(init: Init[WaitingCRB]) extends ComponentDefinition {

  //WaitingCRB Subscriptions
  val rb = requires[ReliableBroadcast];
  val crb = provides[CausalOrderReliableBroadcast];

  //WaitingCRB Component State and Initialization
  val (self, vec) = init match {
    case Init(s: Address, t: Set[Address] @unchecked) => (s, VectorClock.empty(t.toSeq))
  };

  val V = VectorClock.empty(init match { case Init(_, t: Set[Address]) => t.toSeq })
  var pending: ListBuffer[(Address, DataMessage)] = ListBuffer();
  var lsn = 0;

  //WaitingCRB Event Handlers
  crb uponEvent {
    case x: CRB_Broadcast => {
        /* WRITE YOUR CODE HERE */
      var W = VectorClock(V)
      W.set(self,lsn)
      lsn+=1
      trigger(RB_Broadcast(DataMessage(W, x)) -> rb)

    }
  }

  rb uponEvent {
    case x @ RB_Deliver(src: Address, msg: DataMessage) => {
        /* WRITE YOUR CODE HERE */
        pending += ((src,msg))

          while(pending.exists { case (_, DataMessage(wPrime, _)) => wPrime <= V }){

          val entry = pending.find { case (_, DataMessage(wPrime, _)) => wPrime <= V }.get
          pending -= entry

          val (pPrime, DataMessage(_, crbBroadcastEvent)) = entry
        
          crbBroadcastEvent match {
            case CRB_Broadcast(mPrime) =>
            V.inc(pPrime)
            trigger(CRB_Deliver(pPrime, mPrime) -> crb)
          }



        }
    }
  }
}

object BroadcastCheck extends App  {
    // NOTE: this exercise has 3 parts, during development feel free to comment out individual checks.
    // For submission, all checks need to pass.
    checkBEB[BasicBroadcast]();
    checkRB[BasicBroadcast,EagerReliableBroadcast]();
    checkCRB[BasicBroadcast, EagerReliableBroadcast, WaitingCRB]();
}