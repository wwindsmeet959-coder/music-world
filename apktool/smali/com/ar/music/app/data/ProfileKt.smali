.class public final Lcom/ar/music/app/data/ProfileKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final PROFILE_ARTIST_MAX_LEN:I = 0x1e

.field public static final PROFILE_BIO_MAX:I = 0xa0

.field private static final PROFILE_GENRES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final PROFILE_LOCATION_MAX:I = 0x28

.field public static final PROFILE_MAX_ARTISTS:I = 0x8

.field public static final PROFILE_MAX_GENRES:I = 0x6

.field private static final PROFILE_THEMES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/ProfileTheme;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 28

    new-instance v9, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v5, 0xffa53f1cL

    const-wide v7, 0xff5b2233L

    const-string v1, "ember"

    const-string v2, "Ember"

    const-wide v3, 0xffe0653bL

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v1, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v15, 0xff3b5ba9L

    const-wide v17, 0xff2a2d64L

    const-string v11, "aurora"

    const-string v12, "Aurora"

    const-wide v13, 0xff2e8b8bL

    move-object v10, v1

    invoke-direct/range {v10 .. v18}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v2, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v24, 0xff4b2e83L

    const-wide v26, 0xff2a1b4dL

    const-string v20, "dusk"

    const-string v21, "Dusk"

    const-wide v22, 0xff8a5cf5L

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v27}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v3, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v15, 0xff9a2f57L

    const-wide v17, 0xff4a1a33L

    const-string v11, "rose"

    const-string v12, "Rose"

    const-wide v13, 0xffd9557aL

    move-object v10, v3

    invoke-direct/range {v10 .. v18}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v4, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v24, 0xff1f5f45L

    const-wide v26, 0xff143a31L

    const-string v20, "forest"

    const-string v21, "Forest"

    const-wide v22, 0xff3e8e5aL

    move-object/from16 v19, v4

    invoke-direct/range {v19 .. v27}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v5, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v15, 0xff9a6a1eL

    const-wide v17, 0xff4a3413L

    const-string v11, "gold"

    const-string v12, "Gold"

    const-wide v13, 0xffd6a84bL

    move-object v10, v5

    invoke-direct/range {v10 .. v18}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    new-instance v6, Lcom/ar/music/app/data/ProfileTheme;

    const-wide v24, 0xff2e2e33L

    const-wide v26, 0xff141416L

    const-string v20, "mono"

    const-string v21, "Mono"

    const-wide v22, 0xff6b6b70L

    move-object/from16 v19, v6

    invoke-direct/range {v19 .. v27}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    filled-new-array/range {v0 .. v6}, [Lcom/ar/music/app/data/ProfileTheme;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_THEMES:Ljava/util/List;

    const-string v15, "Soul"

    const-string v16, "Country"

    const-string v1, "Pop"

    const-string v2, "Hip-Hop"

    const-string v3, "R&B"

    const-string v4, "Rock"

    const-string v5, "Indie"

    const-string v6, "Electronic"

    const-string v7, "Bollywood"

    const-string v8, "Punjabi"

    const-string v9, "Jazz"

    const-string v10, "Classical"

    const-string v11, "Lo-fi"

    const-string v12, "Metal"

    const-string v13, "Folk"

    const-string v14, "Ambient"

    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_GENRES:Ljava/util/List;

    return-void
.end method

.method public static final consentLine()Ljava/lang/String;
    .locals 1

    const-string v0, "Profiles are stored only on this device. They are not uploaded and cannot be seen by other AR MUSIC users."

    return-object v0
.end method

.method public static final getPROFILE_GENRES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_GENRES:Ljava/util/List;

    return-object v0
.end method

.method public static final getPROFILE_THEMES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/ProfileTheme;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_THEMES:Ljava/util/List;

    return-object v0
.end method

.method public static final normalizeUsername(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "raw"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final profileInitials(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    const-string v0, "displayName"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "username"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_0
    const-string p1, "\\s+"

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    const-string v0, "compile(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "input"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-static {v0}, LN2/o;->Q0(I)V

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    move v2, v0

    :cond_2
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->start()I

    move-result v3

    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->end()I

    move-result v2

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p0, v2, p1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p1, v1

    :goto_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p1

    const-string v2, "toUpperCase(...)"

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-lt p1, v3, :cond_5

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-static {v4, p0}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {v4, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-lt p1, v3, :cond_6

    invoke-static {v3, p0}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_2

    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_7

    invoke-static {v4, p0}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_2

    :cond_7
    const-string p0, "AR"

    :goto_2
    return-object p0
.end method

.method public static final profileTheme(Ljava/lang/String;)Lcom/ar/music/app/data/ProfileTheme;
    .locals 3

    const-string v0, "key"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_THEMES:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ProfileTheme;->getKey()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lcom/ar/music/app/data/ProfileTheme;

    if-nez v1, :cond_2

    sget-object p0, Lcom/ar/music/app/data/ProfileKt;->PROFILE_THEMES:Ljava/util/List;

    invoke-static {p0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    move-object v1, p0

    check-cast v1, Lcom/ar/music/app/data/ProfileTheme;

    :cond_2
    return-object v1
.end method

.method public static final validateDisplayName(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "raw"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    const-string p0, "Add a display name."

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v0, 0x28

    if-le p0, v0, :cond_1

    const-string p0, "Display names can be at most 40 characters."

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static final validateUsername(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    const-string v0, "raw"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Lcom/ar/music/app/data/ProfileKt;->normalizeUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    const-string p0, "Choose a username."

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x3

    if-ge v0, v1, :cond_1

    const-string p0, "Usernames need at least 3 characters."

    goto :goto_3

    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x14

    if-le v0, v1, :cond_2

    const-string p0, "Usernames can be at most 20 characters."

    goto :goto_3

    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_a

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v1

    if-nez v1, :cond_3

    const-string p0, "Start with a letter or number."

    goto :goto_3

    :cond_3
    move v1, v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_7

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x80

    if-lt v2, v3, :cond_6

    :cond_4
    const/16 v3, 0x5f

    if-eq v2, v3, :cond_6

    const/16 v3, 0x2e

    if-ne v2, v3, :cond_5

    goto :goto_1

    :cond_5
    const-string p0, "Use only a\u2013z, 0\u20139, dots and underscores."

    goto :goto_3

    :cond_6
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_7
    const-string v1, "."

    invoke-static {p0, v0, v1}, LN2/v;->l0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    const-string v1, ".."

    invoke-static {p0, v1, v0}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_8

    goto :goto_2

    :cond_8
    const/4 p0, 0x0

    goto :goto_3

    :cond_9
    :goto_2
    const-string p0, "Dots cannot be consecutive or at the end."

    :goto_3
    return-object p0

    :cond_a
    new-instance p0, Ljava/util/NoSuchElementException;

    const-string v0, "Char sequence is empty."

    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
