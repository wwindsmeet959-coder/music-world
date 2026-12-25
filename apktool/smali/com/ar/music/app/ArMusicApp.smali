.class public final Lcom/ar/music/app/ArMusicApp;
.super Landroid/app/Application;
.source "SourceFile"

# interfaces
.implements LF1/f;
.implements Ln2/b;


# static fields
.field public static final synthetic f:I


# instance fields
.field public d:Z

.field public final e:Ll2/d;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ar/music/app/ArMusicApp;->d:Z

    new-instance v0, Ll2/d;

    new-instance v1, LA/G;

    const/16 v2, 0xf

    invoke-direct {v1, v2, p0}, LA/G;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1}, Ll2/d;-><init>(Ll2/e;)V

    iput-object v0, p0, Lcom/ar/music/app/ArMusicApp;->e:Ll2/d;

    return-void
.end method


# virtual methods
.method public final a()LF1/l;
    .locals 27

    move-object/from16 v0, p0

    new-instance v1, LD0/p;

    invoke-direct {v1, v0}, LD0/p;-><init>(Landroid/content/Context;)V

    new-instance v2, LT1/a;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LT1/a;-><init>(Lcom/ar/music/app/ArMusicApp;I)V

    invoke-static {v2}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v2

    iput-object v2, v1, LD0/p;->g:Ljava/lang/Object;

    new-instance v2, LT1/a;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3}, LT1/a;-><init>(Lcom/ar/music/app/ArMusicApp;I)V

    invoke-static {v2}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v2

    iput-object v2, v1, LD0/p;->h:Ljava/lang/Object;

    iget-object v2, v1, LD0/p;->d:Ljava/lang/Object;

    check-cast v2, LS1/i;

    iget-boolean v4, v2, LS1/i;->a:Z

    new-instance v9, LS1/i;

    iget v7, v2, LS1/i;->d:I

    iget-object v8, v2, LS1/i;->e:LH1/j;

    iget-boolean v5, v2, LS1/i;->b:Z

    const/4 v6, 0x0

    move-object v3, v9

    invoke-direct/range {v3 .. v8}, LS1/i;-><init>(ZZZILH1/j;)V

    iput-object v9, v1, LD0/p;->d:Ljava/lang/Object;

    sget-object v15, LR1/b;->a:LR1/b;

    iget-object v2, v1, LD0/p;->f:Ljava/lang/Object;

    check-cast v2, LP1/c;

    iget-object v11, v2, LP1/c;->a:LQ2/s;

    new-instance v3, LP1/c;

    iget-object v4, v2, LP1/c;->n:LP1/b;

    iget-object v5, v2, LP1/c;->o:LP1/b;

    iget-object v12, v2, LP1/c;->b:LQ2/s;

    iget-object v13, v2, LP1/c;->c:LQ2/s;

    iget-object v14, v2, LP1/c;->d:LQ2/s;

    iget-object v6, v2, LP1/c;->f:LQ1/d;

    iget-object v7, v2, LP1/c;->g:Landroid/graphics/Bitmap$Config;

    iget-boolean v8, v2, LP1/c;->h:Z

    iget-boolean v9, v2, LP1/c;->i:Z

    iget-object v10, v2, LP1/c;->j:Landroid/graphics/drawable/Drawable;

    iget-object v0, v2, LP1/c;->k:Landroid/graphics/drawable/Drawable;

    move-object/from16 v26, v1

    iget-object v1, v2, LP1/c;->l:Landroid/graphics/drawable/Drawable;

    iget-object v2, v2, LP1/c;->m:LP1/b;

    move-object/from16 v20, v10

    move-object v10, v3

    move-object/from16 v16, v6

    move-object/from16 v17, v7

    move/from16 v18, v8

    move/from16 v19, v9

    move-object/from16 v21, v0

    move-object/from16 v22, v1

    move-object/from16 v23, v2

    move-object/from16 v24, v4

    move-object/from16 v25, v5

    invoke-direct/range {v10 .. v25}, LP1/c;-><init>(LQ2/s;LQ2/s;LQ2/s;LQ2/s;LR1/b;LQ1/d;Landroid/graphics/Bitmap$Config;ZZLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;LP1/b;LP1/b;LP1/b;)V

    move-object/from16 v0, v26

    iput-object v3, v0, LD0/p;->f:Ljava/lang/Object;

    invoke-virtual {v0}, LD0/p;->g()LF1/l;

    move-result-object v0

    return-object v0
.end method

.method public final b()V
    .locals 2

    iget-boolean v0, p0, Lcom/ar/music/app/ArMusicApp;->d:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ar/music/app/ArMusicApp;->d:Z

    iget-object v0, p0, Lcom/ar/music/app/ArMusicApp;->e:Ll2/d;

    invoke-virtual {v0}, Ll2/d;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT1/b;

    invoke-static {p0}, Ln2/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/ArMusicApp;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    return-void
.end method

.method public final generatedComponent()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/ArMusicApp;->e:Ll2/d;

    invoke-virtual {v0}, Ll2/d;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final onCreate()V
    .locals 1

    invoke-virtual {p0}, Lcom/ar/music/app/ArMusicApp;->b()V

    :try_start_0
    invoke-static {p0}, LF1/a;->a(Landroid/content/Context;)LF1/l;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    return-void
.end method
