.class public final LQ2/l;
.super LQ2/b0;
.source "SourceFile"

# interfaces
.implements LQ2/k;


# instance fields
.field public final h:LQ2/f0;


# direct methods
.method public constructor <init>(LQ2/f0;)V
    .locals 0

    invoke-direct {p0}, LV2/j;-><init>()V

    iput-object p1, p0, LQ2/l;->h:LQ2/f0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Throwable;)Z
    .locals 1

    invoke-virtual {p0}, LQ2/b0;->i()LQ2/f0;

    move-result-object v0

    invoke-virtual {v0, p1}, LQ2/f0;->x(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final j()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final k(Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p0}, LQ2/b0;->i()LQ2/f0;

    move-result-object p1

    iget-object v0, p0, LQ2/l;->h:LQ2/f0;

    invoke-virtual {v0, p1}, LQ2/f0;->r(Ljava/lang/Object;)Z

    return-void
.end method
