package app.keyfr.la.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import app.keyfr.la.R
import app.keyfr.la.i18n.currentLanguage
import app.keyfr.la.platform.Context
import app.keyfr.la.platform.LocalContext

internal fun communityGuidelines(context: Context, tag: String): WhatsNew {
    val names = listOf("guidelines-$tag", "guidelines-${tag.substringBefore('-')}", "guidelines").distinct()
    val text = names.firstNotNullOf { name ->
        runCatching { context.assets.open("community/$name.md").bufferedReader().use { it.readText() } }.getOrNull()
    }
    return WhatsNew.parse(text)
}

@Composable
internal fun CommunityGuidelines(onClose: () -> Unit) {
    val context = LocalContext.current
    val tag = currentLanguage(context).tag
    val notes = remember(context, tag) { communityGuidelines(context, tag) }
    ToolSheet(stringResource(R.string.community_guidelines), onClose, closeButton = true) {
        MarkdownBody(notes)
    }
}
