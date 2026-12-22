/*
 * ePDF Engine (epdf-org) — an open-source PDF engine and toolkit.
 * Part of the ePDF Engine project.  Copyright (c) 2026 Rupesh Borse.
 *
 * Licensed under the Apache License, Version 2.0. See LICENSE at the
 * repository root for the full terms.
 *
 * SPDX-License-Identifier: Apache-2.0
 *
 * Original clean-room work: no third-party or copyleft (AGPL/GPL) code.
 * Cryptography is intentionally out of scope for epdf-org.
 *
 * Author: Rupesh Borse
 */
package com.epdfengine.rb.org.runtime;

/**
 * Thrown when the engine's bounded work queue is full — the signal that the caller
 * should shed load (e.g. a REST layer returning HTTP 503 with {@code Retry-After}).
 */
public final class BackpressureException extends EngineException {
    public BackpressureException(String message) { super(message); }
}
