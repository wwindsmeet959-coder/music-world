.class public final synthetic LV1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    iput p2, p0, LV1/f;->d:I

    iput-object p1, p0, LV1/f;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/f;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->M()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->Y(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    sget-object v0, LV1/T2;->e:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    sget-object v0, LV1/T2;->g:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    const-string v0, ""

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    iput-object v0, v1, LV1/S2;->I:Ljava/lang/String;

    invoke-virtual {v1}, LV1/S2;->v()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->T(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    sget-object v0, LV1/T2;->g:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v1, LV1/T2;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v1, LV1/T2;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_8
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v1, LV1/T2;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->T(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_a
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v1, LV1/T2;->e:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_b
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_c
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_d
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    sget-object v1, LV1/T2;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_e
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->o()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_f
    iget-object v0, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->o()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_10
    sget-object v0, LV1/C1;->d:LV1/C1;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->A(LV1/C1;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_11
    sget-object v0, LV1/T2;->e:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_12
    sget-object v0, LV1/T2;->h:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_13
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->Y(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_14
    sget-object v0, LV1/T2;->e:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_15
    sget-object v0, LV1/T2;->h:LV1/T2;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_16
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->Y(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_17
    const/4 v0, 0x1

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->W(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_18
    sget-object v0, LV1/C1;->h:LV1/C1;

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->A(LV1/C1;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_19
    const/4 v0, 0x0

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->T(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1a
    const/4 v0, 0x0

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->T(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1b
    const/4 v0, 0x0

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->U(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1c
    const/4 v0, 0x0

    iget-object v1, p0, LV1/f;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->U(Z)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
