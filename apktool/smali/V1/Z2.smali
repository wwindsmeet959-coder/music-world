.class public final synthetic LV1/Z2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LV/q;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;LV/q;ZIII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Z2;->d:LV1/j4;

    iput-object p2, p0, LV1/Z2;->e:LV1/S2;

    iput-object p3, p0, LV1/Z2;->f:LV/q;

    iput-boolean p4, p0, LV1/Z2;->g:Z

    iput p5, p0, LV1/Z2;->h:I

    iput p6, p0, LV1/Z2;->i:I

    iput p7, p0, LV1/Z2;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/Z2;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget v4, p0, LV1/Z2;->h:I

    iget v7, p0, LV1/Z2;->j:I

    iget-object v0, p0, LV1/Z2;->d:LV1/j4;

    iget-object v1, p0, LV1/Z2;->e:LV1/S2;

    iget-object v2, p0, LV1/Z2;->f:LV/q;

    iget-boolean v3, p0, LV1/Z2;->g:Z

    invoke-static/range {v0 .. v7}, Lm0/d;->m(LV1/j4;LV1/S2;LV/q;ZILJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
