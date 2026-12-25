.class public final LQ2/d0;
.super LQ2/b0;
.source "SourceFile"


# instance fields
.field public final h:LQ2/f0;

.field public final i:LQ2/e0;

.field public final j:LQ2/l;

.field public final k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQ2/f0;LQ2/e0;LQ2/l;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, LV2/j;-><init>()V

    iput-object p1, p0, LQ2/d0;->h:LQ2/f0;

    iput-object p2, p0, LQ2/d0;->i:LQ2/e0;

    iput-object p3, p0, LQ2/d0;->j:LQ2/l;

    iput-object p4, p0, LQ2/d0;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final j()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k(Ljava/lang/Throwable;)V
    .locals 6

    iget-object p1, p0, LQ2/d0;->j:LQ2/l;

    iget-object v0, p0, LQ2/d0;->h:LQ2/f0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LQ2/f0;->S(LV2/j;)LQ2/l;

    move-result-object v1

    iget-object v2, p0, LQ2/d0;->i:LQ2/e0;

    iget-object v3, p0, LQ2/d0;->k:Ljava/lang/Object;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v2, v1, v3}, LQ2/f0;->b0(LQ2/e0;LQ2/l;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v2, LQ2/e0;->d:LQ2/h0;

    new-instance v4, LV2/h;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, LV2/h;-><init>(I)V

    invoke-virtual {v1, v4, v5}, LV2/j;->d(LV2/j;I)Z

    invoke-static {p1}, LQ2/f0;->S(LV2/j;)LQ2/l;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {v0, v2, p1, v3}, LQ2/f0;->b0(LQ2/e0;LQ2/l;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v2, v3}, LQ2/f0;->E(LQ2/e0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LQ2/f0;->o(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
