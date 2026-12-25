.class public final synthetic LG1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV/q;

.field public final synthetic e:LG1/r;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LV/d;

.field public final synthetic h:Ls0/j;

.field public final synthetic i:F

.field public final synthetic j:Lc0/l;

.field public final synthetic k:Z

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LV/q;LG1/r;Ljava/lang/String;LV/d;Ls0/j;FLc0/l;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/b;->d:LV/q;

    iput-object p2, p0, LG1/b;->e:LG1/r;

    iput-object p3, p0, LG1/b;->f:Ljava/lang/String;

    iput-object p4, p0, LG1/b;->g:LV/d;

    iput-object p5, p0, LG1/b;->h:Ls0/j;

    iput p6, p0, LG1/b;->i:F

    iput-object p7, p0, LG1/b;->j:Lc0/l;

    iput-boolean p8, p0, LG1/b;->k:Z

    iput p9, p0, LG1/b;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LG1/b;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v9

    iget-object v0, p0, LG1/b;->d:LV/q;

    iget-object v1, p0, LG1/b;->e:LG1/r;

    iget-object v2, p0, LG1/b;->f:Ljava/lang/String;

    iget-object v3, p0, LG1/b;->g:LV/d;

    iget-object v4, p0, LG1/b;->h:Ls0/j;

    iget v5, p0, LG1/b;->i:F

    iget-object v6, p0, LG1/b;->j:Lc0/l;

    iget-boolean v7, p0, LG1/b;->k:Z

    invoke-static/range {v0 .. v9}, LG1/t;->c(LV/q;LG1/r;Ljava/lang/String;LV/d;Ls0/j;FLc0/l;ZLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
