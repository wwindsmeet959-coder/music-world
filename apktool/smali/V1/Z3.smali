.class public final synthetic LV1/Z3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:F

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LK2/a;

.field public final synthetic i:LD2/c;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Z3;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/Z3;->e:Ljava/lang/String;

    iput p3, p0, LV1/Z3;->f:F

    iput-object p4, p0, LV1/Z3;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/Z3;->h:LK2/a;

    iput-object p6, p0, LV1/Z3;->i:LD2/c;

    iput p7, p0, LV1/Z3;->j:I

    iput p8, p0, LV1/Z3;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/Z3;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v0, p0, LV1/Z3;->d:Ljava/lang/String;

    iget-object v1, p0, LV1/Z3;->e:Ljava/lang/String;

    iget-object v5, p0, LV1/Z3;->i:LD2/c;

    iget v8, p0, LV1/Z3;->k:I

    iget v2, p0, LV1/Z3;->f:F

    iget-object v3, p0, LV1/Z3;->g:Ljava/lang/String;

    iget-object v4, p0, LV1/Z3;->h:LK2/a;

    invoke-static/range {v0 .. v8}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
