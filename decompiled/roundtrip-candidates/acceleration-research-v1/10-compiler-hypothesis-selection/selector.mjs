// METADATA-ONLY RESEARCH PROTOTYPE. No filesystem, subprocess, JDK, or class API.
// All attestations below are caller-supplied; this is not an acceptance verifier.
export function recommend(input) {
  const result = (decision, reason, hypotheses = [], extra = {}) => ({
    schema: 'compiler-hypothesis-recommendation-prototype-v1',
    decision, reason, hypotheses,
    targetCompilersInvoked: 0,
    acceptedClientClasses: 0,
    ...extra,
  });
  const stop = (reason) => result('STOP', reason);
  if (input.replayForbidden && input.exactSavedContext) {
    return result('CARRY_SAVED_OBSERVATION', 'EXACT_CONTEXT_ALREADY_MEASURED', [], {
      savedDisposition: input.exactSavedContext.disposition,
      savedEvidence: input.exactSavedContext.evidence,
      scopeAcceptanceInferred: false,
    });
  }
  if (!input.closureInventoried) return stop('COMPLETE_ORIGINAL_CLOSURE_UNKNOWN');
  if (!input.originalHeaderBound) return stop('ORIGINAL_HEADER_UNBOUND');
  if (input.previewOrUnknownMinor) return stop('PREVIEW_OR_MINOR_POLICY_UNRESOLVED');
  if (input.unsupportedAttribute) return stop('FROZEN_PARSER_BOUNDARY');
  if (!input.suppliersResolved) return stop('EXACT_SUPPLIER_ABI_UNRESOLVED');
  if (input.checkedExceptionDeclarationConflict) {
    return stop('NO_WITNESSED_EXCEPTION_REPRESENTATION');
  }
  if (input.bridgeNameOrAccessConflict) return stop('BRIDGE_IDENTITY_UNEXPLAINED');
  if (!input.jdk || !input.jdk.executableSha256 || !input.jdk.platformPinsComplete) {
    return stop('EXACT_JDK_IDENTITY_UNRESOLVED');
  }
  // A class version constrains the target, not the original compiler identity.
  if (input.jdk.feature < input.release) return stop('JDK_CANNOT_TARGET_RELEASE');
  if (![8, 17].includes(input.release)) return stop('RELEASE_OUTSIDE_STUDIED_POLICY');
  if (input.jdk.feature !== input.release && !input.alternateLoweringWitness) {
    return stop('RELEASE_EMULATION_WITHOUT_LOWERING_WITNESS');
  }
  if (!Number.isInteger(input.trialsUsed) || input.trialsUsed < 0) {
    return stop('INVALID_HYPOTHESIS_BUDGET');
  }
  if (input.trialsUsed >= 3) return stop('THREE_HYPOTHESES_EXHAUSTED');
  const candidates = Array.isArray(input.candidates) ? input.candidates : [];
  const allowed = new Set(['raw', 'lambda-no-dedup', 'source-repair', 'alternate-jdk']);
  const seen = new Set();
  const excluded = [];
  const admitted = [];
  for (const candidate of candidates) {
    let reason = null;
    if (!allowed.has(candidate.kind)) reason = 'UNKNOWN_CANDIDATE_KIND';
    else if (!candidate.semanticKey || seen.has(candidate.semanticKey)) reason = 'DUPLICATE_OR_UNBOUND_CONTEXT';
    else if (candidate.previouslyMeasured) reason = 'SAVED_MEASUREMENT_DO_NOT_REPLAY';
    else if (!candidate.witness || !candidate.prediction || !candidate.rejectIf) reason = 'MISSING_DISCRIMINATING_WITNESS';
    else if (candidate.changesOriginalMetadata || candidate.forgesDependency) reason = 'UNAUTHORIZED_REPRESENTATION';
    else if (candidate.kind === 'lambda-no-dedup' && !input.lambdaDedupWitness) reason = 'NO_LAMBDA_MULTIPLICITY_WITNESS';
    else if (candidate.kind === 'source-repair' && !candidate.completeSignatureAndInstructionBasis) reason = 'SOURCE_REPAIR_UNBOUND';
    else if (candidate.kind === 'alternate-jdk' && !candidate.exactAlternativeLoweringWitness) reason = 'VERSION_SWEEP_REJECTED';
    if (candidate.semanticKey) seen.add(candidate.semanticKey);
    if (reason) excluded.push({ id: candidate.id, reason });
    else admitted.push(candidate);
  }
  // Caller supplies evidence strength, not an empirical success probability.
  const rank = { 'same-context-lowering': 0, 'original-structure': 1, 'compiler-source': 2 };
  admitted.sort((a, b) => (rank[a.basis] ?? 9) - (rank[b.basis] ?? 9));
  const hypotheses = admitted.slice(0, 3 - input.trialsUsed).map((candidate, i) => ({
    rank: i + 1,
    id: candidate.id,
    kind: candidate.kind,
    semanticKey: candidate.semanticKey,
    witness: candidate.witness,
    prediction: candidate.prediction,
    rejectIf: candidate.rejectIf,
    proposedFlag: candidate.kind === 'lambda-no-dedup' ? '-XDdeduplicateLambdas=false' : null,
    ordinaryMatchPromised: false,
  }));
  return result(hypotheses.length ? 'PROPOSE_METADATA_ONLY' : 'STOP',
    hypotheses.length ? 'BOUNDED_WITNESSED_HYPOTHESES' : 'NO_NEW_MATERIAL_HYPOTHESIS',
    hypotheses, { excluded, unselectedAdmissible: Math.max(0, admitted.length - hypotheses.length) });
}
