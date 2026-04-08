package edu.tcu.cs.hogwartsartifactonline.artifact;

import org.springframework.stereotype.Repository;

@Repository
public interface ArtifactRepository extends JpaRepository<Artifact, String> {
}
