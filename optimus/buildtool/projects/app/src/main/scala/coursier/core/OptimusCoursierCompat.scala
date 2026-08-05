package coursier.core

/** Minimal compatibility shims for APIs present in the internal Coursier used by OBT. */
final case class BomDependency(module: Module, version: String)

final case class MinimizedExclusions(value: Set[(Organization, ModuleName)]) {
  def nonEmpty: Boolean = value.nonEmpty
  def join(other: MinimizedExclusions): MinimizedExclusions = MinimizedExclusions(value ++ other.value)
}

object MinimizedExclusions {
  val zero: MinimizedExclusions = MinimizedExclusions(Set.empty)
}

object CoursierCompat {
  implicit final class DependencyOps(private val dependency: Dependency) extends AnyVal {
    def minimizedExclusions: MinimizedExclusions = MinimizedExclusions(dependency.exclusions)

    def withMinimizedExclusions(exclusions: MinimizedExclusions): Dependency =
      dependency.withExclusions(exclusions.value)
  }

  implicit final class ResolutionOps(private val resolution: Resolution) extends AnyVal {
    def withBoms(boms: Seq[BomDependency]): Resolution = {
      if (boms.nonEmpty) {
        val bomList = boms.map(b => s"${b.module.organization.value}:${b.module.name.value}:${b.version}").mkString(", ")
        throw new UnsupportedOperationException(
          s"This Coursier compatibility layer cannot emulate BOM dependency management for: $bomList")
      }
      resolution
    }
  }
}
