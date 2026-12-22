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
/**
 * Optimization: object streams (/ObjStm) + cross-reference streams (/XRef),
 * image recompression/downsampling, resource deduplication by content hash,
 * on-save subsetting, and optional linearization (fast web view).
 */
package com.epdfengine.rb.org.optimize;
