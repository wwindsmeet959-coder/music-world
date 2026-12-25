.class public final Lt/J;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lt/K;

.field public final synthetic g:Lt/N;


# direct methods
.method public synthetic constructor <init>(Lt/K;Lt/N;I)V
    .locals 0

    iput p3, p0, Lt/J;->e:I

    iput-object p1, p0, Lt/J;->f:Lt/K;

    iput-object p2, p0, Lt/J;->g:Lt/N;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lt/J;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ls0/Q;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lt/J;->g:Lt/N;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ls0/Q;->n0()I

    move-result v0

    invoke-virtual {p1}, Ls0/Q;->m0()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-static {v0, v1}, Ll/i;->a(II)J

    move-result-wide v0

    new-instance v2, Ll/i;

    invoke-direct {v2, v0, v1}, Ll/i;-><init>(J)V

    iget-object v0, p0, Lt/J;->f:Lt/K;

    iput-object v2, v0, Lt/K;->h:Ll/i;

    iput-object p1, v0, Lt/K;->f:Ls0/Q;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/Q;

    if-eqz p1, :cond_1

    iget-object v0, p0, Lt/J;->g:Lt/N;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ls0/Q;->n0()I

    move-result v0

    invoke-virtual {p1}, Ls0/Q;->m0()I

    move-result v1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    invoke-static {v0, v1}, Ll/i;->a(II)J

    move-result-wide v0

    new-instance v2, Ll/i;

    invoke-direct {v2, v0, v1}, Ll/i;-><init>(J)V

    iget-object v0, p0, Lt/J;->f:Lt/K;

    iput-object v2, v0, Lt/K;->g:Ll/i;

    iput-object p1, v0, Lt/K;->d:Ls0/Q;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
