.class public final Lcom/ar/music/app/data/prefs/PrefsModule;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/data/prefs/PrefsModule;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ar/music/app/data/prefs/PrefsModule;

    invoke-direct {v0}, Lcom/ar/music/app/data/prefs/PrefsModule;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/prefs/PrefsModule;->INSTANCE:Lcom/ar/music/app/data/prefs/PrefsModule;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final provideJson$lambda$0(Le3/f;)Lq2/y;
    .locals 1

    const-string v0, "$this$Json"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Le3/f;->c:Z

    iput-boolean v0, p0, Le3/f;->a:Z

    iput-boolean v0, p0, Le3/f;->d:Z

    iput-boolean v0, p0, Le3/f;->g:Z

    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method


# virtual methods
.method public final provideDataStore(Landroid/content/Context;)Lh1/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lh1/h;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->access$getArDataStore(Landroid/content/Context;)Lh1/h;

    move-result-object p1

    return-object p1
.end method

.method public final provideJson()Le3/c;
    .locals 22

    sget-object v0, Le3/c;->d:Le3/b;

    const-string v1, "from"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Le3/f;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v2, v0, Le3/c;->a:Le3/h;

    iget-boolean v3, v2, Le3/h;->a:Z

    iput-boolean v3, v1, Le3/f;->a:Z

    iget-boolean v3, v2, Le3/h;->f:Z

    iput-boolean v3, v1, Le3/f;->b:Z

    iget-boolean v3, v2, Le3/h;->b:Z

    iput-boolean v3, v1, Le3/f;->c:Z

    iget-boolean v3, v2, Le3/h;->c:Z

    iput-boolean v3, v1, Le3/f;->d:Z

    iget-boolean v3, v2, Le3/h;->e:Z

    iput-boolean v3, v1, Le3/f;->e:Z

    iget-object v4, v2, Le3/h;->g:Ljava/lang/String;

    iput-object v4, v1, Le3/f;->f:Ljava/lang/String;

    iget-boolean v5, v2, Le3/h;->h:Z

    iput-boolean v5, v1, Le3/f;->g:Z

    iget-object v5, v2, Le3/h;->j:Ljava/lang/String;

    iput-object v5, v1, Le3/f;->h:Ljava/lang/String;

    iget-object v6, v2, Le3/h;->p:Le3/a;

    iput-object v6, v1, Le3/f;->i:Le3/a;

    iget-boolean v7, v2, Le3/h;->l:Z

    iput-boolean v7, v1, Le3/f;->j:Z

    iget-boolean v7, v2, Le3/h;->m:Z

    iput-boolean v7, v1, Le3/f;->k:Z

    iget-boolean v7, v2, Le3/h;->n:Z

    iput-boolean v7, v1, Le3/f;->l:Z

    iget-boolean v7, v2, Le3/h;->o:Z

    iput-boolean v7, v1, Le3/f;->m:Z

    iget-boolean v7, v2, Le3/h;->k:Z

    iput-boolean v7, v1, Le3/f;->n:Z

    iget-boolean v7, v2, Le3/h;->d:Z

    iput-boolean v7, v1, Le3/f;->o:Z

    iget-boolean v2, v2, Le3/h;->i:Z

    iput-boolean v2, v1, Le3/f;->p:Z

    iget-object v0, v0, Le3/c;->b:LI0/E;

    iput-object v0, v1, Le3/f;->q:LI0/E;

    invoke-static {v1}, Lcom/ar/music/app/data/prefs/PrefsModule;->provideJson$lambda$0(Le3/f;)Lq2/y;

    if-eqz v2, :cond_2

    const-string v0, "type"

    invoke-static {v5, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Le3/a;->e:Le3/a;

    if-ne v6, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Class discriminator should not be specified when array polymorphism is specified"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    const-string v0, "    "

    if-nez v3, :cond_4

    invoke-static {v4, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Indent should not be specified when default printing mode is used"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-static {v4, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    const/4 v0, 0x0

    :goto_1
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v0, v2, :cond_7

    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x20

    if-eq v2, v3, :cond_6

    const/16 v3, 0x9

    if-eq v2, v3, :cond_6

    const/16 v3, 0xd

    if-eq v2, v3, :cond_6

    const/16 v3, 0xa

    if-ne v2, v3, :cond_5

    goto :goto_2

    :cond_5
    const-string v0, "Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had "

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_7
    :goto_3
    new-instance v0, Le3/h;

    move-object v5, v0

    iget-boolean v6, v1, Le3/f;->a:Z

    iget-boolean v7, v1, Le3/f;->c:Z

    iget-boolean v8, v1, Le3/f;->d:Z

    iget-boolean v13, v1, Le3/f;->g:Z

    iget-boolean v2, v1, Le3/f;->m:Z

    move/from16 v20, v2

    iget-object v2, v1, Le3/f;->i:Le3/a;

    move-object/from16 v21, v2

    iget-boolean v9, v1, Le3/f;->o:Z

    iget-boolean v10, v1, Le3/f;->e:Z

    iget-boolean v11, v1, Le3/f;->b:Z

    iget-object v12, v1, Le3/f;->f:Ljava/lang/String;

    iget-boolean v14, v1, Le3/f;->p:Z

    iget-object v15, v1, Le3/f;->h:Ljava/lang/String;

    iget-boolean v2, v1, Le3/f;->n:Z

    move/from16 v16, v2

    iget-boolean v2, v1, Le3/f;->j:Z

    move/from16 v17, v2

    iget-boolean v2, v1, Le3/f;->k:Z

    move/from16 v18, v2

    iget-boolean v2, v1, Le3/f;->l:Z

    move/from16 v19, v2

    invoke-direct/range {v5 .. v21}, Le3/h;-><init>(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZZZZLe3/a;)V

    new-instance v2, Le3/l;

    iget-object v1, v1, Le3/f;->q:LI0/E;

    const-string v3, "module"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v2, v0, v1}, Le3/c;-><init>(Le3/h;LI0/E;)V

    return-object v2
.end method
