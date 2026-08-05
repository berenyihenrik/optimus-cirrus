package optimus.platform.annotations

import scala.annotation.StaticAnnotation

final class discouraged extends StaticAnnotation
final class deprecating(message: String = "", suggestion: String = "") extends StaticAnnotation
final class deprecatingNew extends StaticAnnotation
final class nodeSync extends StaticAnnotation
final class parallelizable extends StaticAnnotation
final class sequential extends StaticAnnotation
final class nodeSyncLift extends StaticAnnotation
final class valAccessor extends StaticAnnotation
final class poisoned extends StaticAnnotation
final class elevated extends StaticAnnotation
final class alwaysAutoAsyncArgs extends StaticAnnotation
final class miscFlags extends StaticAnnotation
final class scenarioIndependentTransparent extends StaticAnnotation
final class exported extends StaticAnnotation
final class backingStore extends StaticAnnotation
final class byInstanceOnly extends StaticAnnotation
final class tweakable extends StaticAnnotation
final class nonTweakable extends StaticAnnotation
final class scenarioIndependentInternal extends StaticAnnotation
final class onlyTweakableArg extends StaticAnnotation
final class defNodeCreator extends StaticAnnotation
final class defAsyncCreator extends StaticAnnotation
final class defJobCreator extends StaticAnnotation
final class valNodeCreator extends StaticAnnotation
final class nodeLift extends StaticAnnotation
final class nodeLiftQueued extends StaticAnnotation
final class propertyNodeLift extends StaticAnnotation
final class withNodeClassID extends StaticAnnotation
final class captureByValue extends StaticAnnotation
final class nodeLiftByName extends StaticAnnotation
final class nodeLiftByValue extends StaticAnnotation
final class handle extends StaticAnnotation
final class expectingTweaks extends StaticAnnotation
final class tweakOperator extends StaticAnnotation
final class autoGenCreation extends StaticAnnotation
final class c2p extends StaticAnnotation
final class suppressAutoAsync extends StaticAnnotation
final class assumeParallelizableInClosure extends StaticAnnotation
final class closuresEnterGraph extends StaticAnnotation
final class withLocationTag extends StaticAnnotation
