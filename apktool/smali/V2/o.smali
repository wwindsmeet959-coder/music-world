.class public final LV2/o;
.super LQ2/s;
.source "SourceFile"

# interfaces
.implements LQ2/C;


# instance fields
.field public final synthetic f:LQ2/C;

.field public final g:LQ2/s;

.field public final h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LQ2/s;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, LQ2/s;-><init>()V

    instance-of v0, p1, LQ2/C;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LQ2/C;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, LQ2/A;->a:LQ2/C;

    :cond_1
    iput-object v0, p0, LV2/o;->f:LQ2/C;

    iput-object p1, p0, LV2/o;->g:LQ2/s;

    iput-object p2, p0, LV2/o;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final R(Lu2/i;Ljava/lang/Runnable;)V
    .locals 1

    iget-object v0, p0, LV2/o;->g:LQ2/s;

    invoke-virtual {v0, p1, p2}, LQ2/s;->R(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final S(Lu2/i;Ljava/lang/Runnable;)V
    .locals 1

    iget-object v0, p0, LV2/o;->g:LQ2/s;

    invoke-virtual {v0, p1, p2}, LQ2/s;->S(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final T(Lu2/i;)Z
    .locals 1

    iget-object v0, p0, LV2/o;->g:LQ2/s;

    invoke-virtual {v0, p1}, LQ2/s;->T(Lu2/i;)Z

    move-result p1

    return p1
.end method

.method public final n(JLQ2/h;)V
    .locals 1

    iget-object v0, p0, LV2/o;->f:LQ2/C;

    invoke-interface {v0, p1, p2, p3}, LQ2/C;->n(JLQ2/h;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LV2/o;->h:Ljava/lang/String;

    return-object v0
.end method
