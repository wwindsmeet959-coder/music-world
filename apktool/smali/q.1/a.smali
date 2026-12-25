.class public final Lq/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lq/n;

.field public final synthetic g:LD2/a;

.field public final synthetic h:LV/q;

.field public final synthetic i:LA/w;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lq/n;LD2/a;LV/q;LA/w;II)V
    .locals 0

    iput p6, p0, Lq/a;->e:I

    iput-object p1, p0, Lq/a;->f:Lq/n;

    iput-object p2, p0, Lq/a;->g:LD2/a;

    iput-object p3, p0, Lq/a;->h:LV/q;

    iput-object p4, p0, Lq/a;->i:LA/w;

    iput p5, p0, Lq/a;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lq/a;->e:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lq/a;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v4, p0, Lq/a;->i:LA/w;

    iget-object v1, p0, Lq/a;->f:Lq/n;

    iget-object v2, p0, Lq/a;->g:LD2/a;

    iget-object v3, p0, Lq/a;->h:LV/q;

    invoke-static/range {v1 .. v6}, Ld1/S;->a(Lq/n;LD2/a;LV/q;LA/w;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lq/a;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object v3, p0, Lq/a;->i:LA/w;

    iget-object v0, p0, Lq/a;->f:Lq/n;

    iget-object v1, p0, Lq/a;->g:LD2/a;

    iget-object v2, p0, Lq/a;->h:LV/q;

    invoke-static/range {v0 .. v5}, Ld1/S;->a(Lq/n;LD2/a;LV/q;LA/w;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
