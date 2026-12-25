package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

@Composable
fun SearchScreen(
    query: String,
    headingLabel: String?,
    recentSearches: List<String>,
    results: List<Track>,
    isSearching: Boolean,
    currentTrackId: String?,
    likedIds: Set<String>,
    onQueryChange: (String) -> Unit,
    onRunSearch: (String, String?) -> Unit,
    onClearSearch: () -> Unit,
    onClearRecentSearches: () -> Unit,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onMoreTrack: (Track) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 190.dp)
    ) {
        item(key = "search_header") {
            Column {
                Text(
                    text = "EXPLORE · AR STREAM CATALOG",
                    color = p.ink3,
                    fontFamily = ARMono,
                    fontSize = 10.sp,
                    letterSpacing = 1.4.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row {
                    Text("Find your next ", color = p.ink, fontFamily = ARSerif, fontSize = 36.sp)
                    Text("listen.", color = art.primary, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 36.sp)
                }
            }
        }

        item(key = "search_input") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    placeholder = { Text("Search songs, artists, albums…", color = p.ink3, fontSize = 14.sp) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = p.ink2) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = onClearSearch) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear", tint = p.ink2)
                            }
                        }
                    },
                    shape = RoundedCornerShape(999.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onRunSearch(query, null) }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = p.ink,
                        unfocusedTextColor = p.ink,
                        focusedBorderColor = art.primary,
                        unfocusedBorderColor = p.glassBorder,
                        focusedContainerColor = p.glassBg,
                        unfocusedContainerColor = p.glassBg,
                        cursorColor = art.primary
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Button(
                    onClick = { onRunSearch(query, null) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = art.primary,
                        contentColor = if (p.isDark) Color.Black else Color.White
                    ),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isSearching) "Searching…" else "Search", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        if (recentSearches.isNotEmpty()) {
            item(key = "recent_searches") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionHeader(
                        eyebrow = "Pick up where you left off",
                        title = "Recent searches",
                        actionLabel = "Clear all",
                        onAction = onClearRecentSearches
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(recentSearches, key = { "rec_q_$it" }) { term ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(p.glassBg)
                                    .clickable { onRunSearch(term, null) }
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(term, color = p.ink2, fontSize = 12.5.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }
        }

        item(key = "trending_searches") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(eyebrow = "What people are looking for", title = "Trending searches")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(EditorialCopy.trendingQueries, key = { "tr_q_$it" }) { term ->
                        GlassChip(text = term, selected = false, onClick = { onRunSearch(term, null) })
                    }
                }
            }
        }

        item(key = "search_results") {
            val eyebrow = when {
                isSearching -> "SEARCHING CATALOG…"
                results.isNotEmpty() -> "${results.size} TRACKS FOUND"
                else -> "RESULTS"
            }
            val title = when {
                isSearching -> headingLabel ?: "Searching \"$query\"…"
                !headingLabel.isNullOrBlank() -> headingLabel
                query.isNotBlank() && results.isNotEmpty() -> "Results for \"$query\""
                else -> "Tap a chip or search above"
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = eyebrow, title = title)
                StudioTrackTable(
                    tracks = results,
                    currentTrackId = currentTrackId,
                    likedIds = likedIds,
                    emptyMessage = if (isSearching) "Searching AR Stream catalog…" else "Search any song, artist, or album to play instantly.",
                    onTrackClick = { onPlayTrack(it, results) },
                    onToggleLike = onToggleLike,
                    onAddToQueue = onAddToQueue,
                    onMoreTrack = onMoreTrack
                )
            }
        }
    }
}
