.class public final synthetic LV1/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:LD2/a;

.field public final synthetic f:LV/q;

.field public final synthetic g:F

.field public final synthetic h:Z

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(ZLD2/a;LV/q;FZLjava/lang/String;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/X;->d:Z

    iput-object p2, p0, LV1/X;->e:LD2/a;

    iput-object p3, p0, LV1/X;->f:LV/q;

    iput p4, p0, LV1/X;->g:F

    iput-boolean p5, p0, LV1/X;->h:Z

    iput-object p6, p0, LV1/X;->i:Ljava/lang/String;

    iput p7, p0, LV1/X;->j:I

    iput p8, p0, LV1/X;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/X;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v5, p0, LV1/X;->i:Ljava/lang/String;

    iget v8, p0, LV1/X;->k:I

    iget-boolean v0, p0, LV1/X;->d:Z

    iget-object v1, p0, LV1/X;->e:LD2/a;

    iget-object v2, p0, LV1/X;->f:LV/q;

    iget v3, p0, LV1/X;->g:F

    iget-boolean v4, p0, LV1/X;->h:Z

    invoke-static/range {v0 .. v8}, Lp3/d;->h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
