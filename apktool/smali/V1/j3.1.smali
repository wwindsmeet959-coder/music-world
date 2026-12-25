.class public final synthetic LV1/j3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LV1/S2;II)V
    .locals 0

    iput p3, p0, LV1/j3;->d:I

    iput-object p1, p0, LV1/j3;->e:LV1/S2;

    iput p2, p0, LV1/j3;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/j3;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/j3;->e:LV1/S2;

    iget v1, p0, LV1/j3;->f:I

    invoke-virtual {v0, v1}, LV1/S2;->H(I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget v0, p0, LV1/j3;->f:I

    add-int/lit8 v1, v0, 0x1

    iget-object v2, p0, LV1/j3;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->O(II)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget v0, p0, LV1/j3;->f:I

    add-int/lit8 v1, v0, -0x1

    iget-object v2, p0, LV1/j3;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->O(II)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV1/j3;->e:LV1/S2;

    iget v1, p0, LV1/j3;->f:I

    invoke-virtual {v0, v1}, LV1/S2;->H(I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
