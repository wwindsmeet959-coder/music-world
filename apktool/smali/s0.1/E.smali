.class public final Ls0/E;
.super Ls0/P;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Ls0/E;->b:I

    iput-object p2, p0, Ls0/E;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()LP0/k;
    .locals 1

    iget v0, p0, Ls0/E;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/E;->c:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getLayoutDirection()LP0/k;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ls0/E;->c:Ljava/lang/Object;

    check-cast v0, Lu0/N;

    invoke-interface {v0}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Ls0/E;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ls0/E;->c:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getRoot()Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget v0, v0, Ls0/Q;->d:I

    return v0

    :pswitch_0
    iget-object v0, p0, Ls0/E;->c:Ljava/lang/Object;

    check-cast v0, Lu0/N;

    invoke-virtual {v0}, Ls0/Q;->n0()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
