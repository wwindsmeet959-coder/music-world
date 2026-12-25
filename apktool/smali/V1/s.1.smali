.class public final synthetic LV1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Lt/Z;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;Lt/Z;II)V
    .locals 0

    iput p5, p0, LV1/s;->d:I

    iput-object p1, p0, LV1/s;->e:LV1/j4;

    iput-object p2, p0, LV1/s;->f:LV1/S2;

    iput-object p3, p0, LV1/s;->g:Lt/Z;

    iput p4, p0, LV1/s;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/s;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, LV1/V3;->b(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, LE1/b;->j(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, LV1/B1;->e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, LE1/b;->i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, Lp3/l;->i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, Lp3/l;->i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    iget p2, p0, LV1/s;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s;->g:Lt/Z;

    iget-object v1, p0, LV1/s;->e:LV1/j4;

    iget-object v2, p0, LV1/s;->f:LV1/S2;

    invoke-static {v1, v2, v0, p1, p2}, Landroid/support/v4/media/session/b;->e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
