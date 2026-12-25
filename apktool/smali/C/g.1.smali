.class public final LC/g;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV/q;LD2/a;ZI)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LC/g;->e:I

    .line 1
    iput-object p1, p0, LC/g;->h:Ljava/lang/Object;

    iput-object p2, p0, LC/g;->i:Ljava/lang/Object;

    iput-boolean p3, p0, LC/g;->f:Z

    iput p4, p0, LC/g;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ZLO0/f;LC/X;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LC/g;->e:I

    .line 2
    iput-boolean p1, p0, LC/g;->f:Z

    iput-object p2, p0, LC/g;->h:Ljava/lang/Object;

    iput-object p3, p0, LC/g;->i:Ljava/lang/Object;

    iput p4, p0, LC/g;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/g;->e:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LC/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/g;->h:Ljava/lang/Object;

    check-cast v0, LO0/f;

    iget-object v1, p0, LC/g;->i:Ljava/lang/Object;

    check-cast v1, LC/X;

    iget-boolean v2, p0, LC/g;->f:Z

    invoke-static {v2, v0, v1, p1, p2}, Lp3/d;->n(ZLO0/f;LC/X;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LC/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/g;->i:Ljava/lang/Object;

    check-cast v0, LD2/a;

    iget-boolean v1, p0, LC/g;->f:Z

    iget-object v2, p0, LC/g;->h:Ljava/lang/Object;

    check-cast v2, LV/q;

    invoke-static {v2, v0, v1, p1, p2}, Lp3/d;->l(LV/q;LD2/a;ZLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
