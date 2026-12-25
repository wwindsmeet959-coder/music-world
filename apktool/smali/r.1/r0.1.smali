.class public final Lr/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/X;


# instance fields
.field public final synthetic a:Lr/w0;

.field public final synthetic b:Lr/t0;


# direct methods
.method public constructor <init>(Lr/w0;Lr/t0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr/r0;->a:Lr/w0;

    iput-object p2, p0, Lr/r0;->b:Lr/t0;

    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 6

    iget-object v0, p0, Lr/r0;->a:Lr/w0;

    invoke-virtual {v0, p1}, Lr/w0;->g(F)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lr/w0;->d(J)J

    move-result-wide v1

    iget-object p1, p0, Lr/r0;->b:Lr/t0;

    iget-object p1, p1, Lr/t0;->a:Lr/w0;

    const/4 v3, 0x2

    iput v3, p1, Lr/w0;->g:I

    iget-object v4, p1, Lr/w0;->b:Lp/q0;

    if-eqz v4, :cond_1

    iget-object v5, p1, Lr/w0;->a:Lr/o0;

    invoke-interface {v5}, Lr/o0;->d()Z

    move-result v5

    if-nez v5, :cond_0

    iget-object v5, p1, Lr/w0;->a:Lr/o0;

    invoke-interface {v5}, Lr/o0;->a()Z

    move-result v5

    if-eqz v5, :cond_1

    :cond_0
    iget v3, p1, Lr/w0;->g:I

    iget-object p1, p1, Lr/w0;->j:LA/J;

    invoke-interface {v4, v1, v2, v3, p1}, Lp/q0;->e(JILA/J;)J

    move-result-wide v1

    goto :goto_0

    :cond_1
    iget-object v4, p1, Lr/w0;->h:Lr/X;

    invoke-static {p1, v4, v1, v2, v3}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    move-result-wide v1

    :goto_0
    invoke-virtual {v0, v1, v2}, Lr/w0;->f(J)F

    move-result p1

    invoke-virtual {v0, p1}, Lr/w0;->c(F)F

    move-result p1

    return p1
.end method
