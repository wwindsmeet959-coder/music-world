.class public final synthetic LV1/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LR/a;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LD2/a;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LR/a;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/H0;->d:LR/a;

    iput-object p2, p0, LV1/H0;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/H0;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/H0;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/H0;->h:LD2/a;

    iput-object p6, p0, LV1/H0;->i:Ljava/lang/String;

    iput-object p7, p0, LV1/H0;->j:Ljava/lang/String;

    iput-object p8, p0, LV1/H0;->k:LR/a;

    iput p9, p0, LV1/H0;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/H0;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v9

    iget-object v0, p0, LV1/H0;->d:LR/a;

    iget-object v7, p0, LV1/H0;->k:LR/a;

    iget-object v1, p0, LV1/H0;->e:Ljava/lang/String;

    iget-object v2, p0, LV1/H0;->f:Ljava/lang/String;

    iget-object v3, p0, LV1/H0;->g:Ljava/lang/String;

    iget-object v4, p0, LV1/H0;->h:LD2/a;

    iget-object v5, p0, LV1/H0;->i:Ljava/lang/String;

    iget-object v6, p0, LV1/H0;->j:Ljava/lang/String;

    invoke-static/range {v0 .. v9}, Lp3/l;->h(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
