.class public final synthetic LV1/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;Ljava/util/List;II)V
    .locals 0

    .line 1
    iput p5, p0, LV1/s1;->d:I

    iput-object p1, p0, LV1/s1;->f:LV1/j4;

    iput-object p2, p0, LV1/s1;->g:LV1/S2;

    iput-object p3, p0, LV1/s1;->e:Ljava/util/List;

    iput p4, p0, LV1/s1;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;II)V
    .locals 0

    .line 2
    iput p5, p0, LV1/s1;->d:I

    iput-object p1, p0, LV1/s1;->e:Ljava/util/List;

    iput-object p2, p0, LV1/s1;->f:LV1/j4;

    iput-object p3, p0, LV1/s1;->g:LV1/S2;

    iput p4, p0, LV1/s1;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/s1;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LV1/s1;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s1;->f:LV1/j4;

    iget-object v1, p0, LV1/s1;->g:LV1/S2;

    iget-object v2, p0, LV1/s1;->e:Ljava/util/List;

    invoke-static {p2, p1, v1, v0, v2}, LV1/B1;->b(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LV1/s1;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s1;->e:Ljava/util/List;

    iget-object v1, p0, LV1/s1;->f:LV1/j4;

    iget-object v2, p0, LV1/s1;->g:LV1/S2;

    invoke-static {p2, p1, v2, v1, v0}, LV1/B1;->h(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    iget p2, p0, LV1/s1;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s1;->e:Ljava/util/List;

    iget-object v1, p0, LV1/s1;->f:LV1/j4;

    iget-object v2, p0, LV1/s1;->g:LV1/S2;

    invoke-static {p2, p1, v2, v1, v0}, LV1/B1;->a(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    iget p2, p0, LV1/s1;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/s1;->f:LV1/j4;

    iget-object v1, p0, LV1/s1;->g:LV1/S2;

    iget-object v2, p0, LV1/s1;->e:Ljava/util/List;

    invoke-static {p2, p1, v1, v0, v2}, LV1/B1;->c(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
