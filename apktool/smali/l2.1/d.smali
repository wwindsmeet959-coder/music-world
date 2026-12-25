.class public final Ll2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln2/b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private volatile d:Ljava/lang/Object;

.field private final e:Ljava/lang/Object;

.field private final f:Ll2/e;


# direct methods
.method public constructor <init>(Ll2/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Ll2/d;->e:Ljava/lang/Object;

    iput-object p1, p0, Ll2/d;->f:Ll2/e;

    return-void
.end method


# virtual methods
.method public generatedComponent()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Ll2/d;->d:Ljava/lang/Object;

    if-nez v0, :cond_1

    iget-object v0, p0, Ll2/d;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Ll2/d;->d:Ljava/lang/Object;

    if-nez v1, :cond_0

    iget-object v1, p0, Ll2/d;->f:Ll2/e;

    check-cast v1, LA/G;

    new-instance v2, Lm2/a;

    iget-object v1, v1, LA/G;->e:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/ArMusicApp;

    invoke-direct {v2, v1}, Lm2/a;-><init>(Landroid/content/Context;)V

    new-instance v1, LT1/l;

    invoke-direct {v1, v2}, LT1/l;-><init>(Lm2/a;)V

    iput-object v1, p0, Ll2/d;->d:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    iget-object v0, p0, Ll2/d;->d:Ljava/lang/Object;

    return-object v0
.end method
