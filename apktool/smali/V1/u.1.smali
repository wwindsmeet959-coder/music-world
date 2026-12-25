.class public final synthetic LV1/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/Object;II)V
    .locals 0

    iput p4, p0, LV1/u;->d:I

    iput-boolean p1, p0, LV1/u;->e:Z

    iput-object p2, p0, LV1/u;->g:Ljava/lang/Object;

    iput p3, p0, LV1/u;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/u;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LV1/u;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-boolean v0, p0, LV1/u;->e:Z

    iget-object v1, p0, LV1/u;->g:Ljava/lang/Object;

    check-cast v1, LV/q;

    invoke-static {v0, v1, p1, p2}, La/a;->L(ZLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LV1/u;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-boolean v0, p0, LV1/u;->e:Z

    iget-object v1, p0, LV1/u;->g:Ljava/lang/Object;

    check-cast v1, LD2/a;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->c(ZLD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
