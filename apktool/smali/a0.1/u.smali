.class public final La0/u;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:La0/t;


# direct methods
.method public synthetic constructor <init>(La0/t;I)V
    .locals 0

    iput p2, p0, La0/u;->e:I

    iput-object p1, p0, La0/u;->f:La0/t;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, La0/u;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, La0/u;->f:La0/t;

    iget-object v1, v0, LV/p;->d:LV/p;

    iget-boolean v1, v1, LV/p;->p:Z

    if-eqz v1, :cond_0

    invoke-static {v0}, La0/d;->A(La0/t;)V

    :cond_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, La0/u;->f:La0/t;

    invoke-virtual {v0}, La0/t;->I0()La0/l;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
